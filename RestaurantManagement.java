package java_mini_project;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class RestaurantManagement extends JFrame {

    JTextField itemField, priceField, categoryField;
    JTable table;
    DefaultTableModel model;

    public RestaurantManagement() {

        setTitle("Restaurant Management System");
        setSize(900,550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ===== HEADER =====
        JPanel header = new JPanel();
        header.setBackground(new Color(180,40,40));
        JLabel title = new JLabel("🍽 Restaurant Menu Manager");
        title.setFont(new Font("Segoe UI",Font.BOLD,28));
        title.setForeground(Color.WHITE);
        header.add(title);
        add(header,BorderLayout.NORTH);

        // ===== INPUT PANEL =====
        JPanel inputPanel = new JPanel();
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Menu Item"));
        inputPanel.setLayout(new GridLayout(4,2,10,10));
        inputPanel.setBackground(new Color(245,245,245));

        inputPanel.add(new JLabel("Item Name:"));
        itemField = new JTextField();
        inputPanel.add(itemField);

        inputPanel.add(new JLabel("Price:"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        inputPanel.add(new JLabel("Category:"));
        categoryField = new JTextField();
        inputPanel.add(categoryField);

        JButton addBtn = new JButton("Add Item");
        JButton deleteBtn = new JButton("Delete Item");

        addBtn.setBackground(new Color(46,204,113));
        addBtn.setForeground(Color.WHITE);

        deleteBtn.setBackground(new Color(231,76,60));
        deleteBtn.setForeground(Color.WHITE);

        inputPanel.add(addBtn);
        inputPanel.add(deleteBtn);

        add(inputPanel,BorderLayout.WEST);

        // ===== TABLE =====
        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Item");
        model.addColumn("Price");
        model.addColumn("Category");

        table = new JTable(model);
        table.setRowHeight(28);
        table.setFont(new Font("Segoe UI",Font.PLAIN,14));

        JScrollPane scroll = new JScrollPane(table);
        add(scroll,BorderLayout.CENTER);

        // ===== BOTTOM PANEL =====
        JPanel bottom = new JPanel();

        JButton refreshBtn = new JButton("Refresh Menu");

        refreshBtn.setBackground(new Color(52,152,219));
        refreshBtn.setForeground(Color.WHITE);

        bottom.add(refreshBtn);

        add(bottom,BorderLayout.SOUTH);

        // ===== BUTTON ACTIONS =====
        addBtn.addActionListener(e -> addItem());
        deleteBtn.addActionListener(e -> deleteItem());
        refreshBtn.addActionListener(e -> loadMenu());

        loadMenu();

        setVisible(true);
    }

    // ===== ADD ITEM =====
    public void addItem() {

        try {

            Connection con = connect.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "insert into menu(item_name,price,category) values(?,?,?)");

            ps.setString(1,itemField.getText());
            ps.setInt(2,Integer.parseInt(priceField.getText()));
            ps.setString(3,categoryField.getText());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Item Added Successfully");

            loadMenu();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    // ===== DELETE ITEM =====
    public void deleteItem() {

        int row = table.getSelectedRow();

        if(row==-1){
            JOptionPane.showMessageDialog(this,"Select item first");
            return;
        }

        int id = (int) model.getValueAt(row,0);

        try{

            Connection con = connect.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "delete from menu where id=?");

            ps.setInt(1,id);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,"Item Deleted");

            loadMenu();

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    // ===== LOAD MENU =====
    public void loadMenu() {

        try{

            model.setRowCount(0);

            Connection con = connect.getConnection();

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("select * from menu");

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("item_name"),
                        rs.getInt("price"),
                        rs.getString("category")
                });
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        new RestaurantManagement();
    }
}
