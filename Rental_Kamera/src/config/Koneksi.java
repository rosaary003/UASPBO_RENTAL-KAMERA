/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;


import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;
    
/**
 *
 * @author USER
 */
public class Koneksi {
    private static Connection koneksi;

    public static Connection getKoneksi() {

        try {

            if (koneksi == null || koneksi.isClosed()) {

                String url = "jdbc:mysql://localhost:3306/db_rental_kamera";

                String user = "root";

                String password = "";

                DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());

                koneksi = DriverManager.getConnection(url, user, password);

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Koneksi Gagal\n" + e.getMessage());

        }

        return koneksi;
    }
    
}
