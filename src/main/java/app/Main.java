/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app; // Pastikan nama package sesuai dengan tempat Main.java Anda berada

import view.MahasiswaView;
import controller.MahasiswaController;

public class Main {
    public static void main(String[] args) {
        
        // Menjalankan aplikasi GUI di thread yang aman (opsional tapi sangat disarankan untuk Java Swing)
        java.awt.EventQueue.invokeLater(() -> {
            
            // 1. Buat objek View (Jendela Antarmuka)
            MahasiswaView view = new MahasiswaView();
            
            // 2. Buat objek Controller dan hubungkan dengan View
            MahasiswaController controller = new MahasiswaController(view);
            
            // 3. Tampilkan jendela aplikasi ke layar
            view.tampilkan(); 
            // Catatan: Jika method tampilkan() error, Anda bisa menggantinya dengan view.setVisible(true);
        });
    }
}

