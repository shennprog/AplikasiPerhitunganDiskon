package FormDiskon;

import javax.swing.*;
import java.awt.event.*;

/**
 * Aplikasi Perhitungan Diskon
 * Fitur:
 * - Input harga asli
 * - Pilih diskon via JComboBox atau JSlider
 * - Tambahkan kode kupon (contoh: HEMAT10)
 * - Tampilkan harga akhir dan penghematan
 * - Simpan riwayat perhitungan
 */
public class FormDiskon extends javax.swing.JFrame {

    public FormDiskon() {
        initComponents();
        setLocationRelativeTo(null);
        isiComboDiskon();
        setTitle("Aplikasi Perhitungan Diskon");
    }

    private void isiComboDiskon() {
        cmbDiskon.addItem("10");
        cmbDiskon.addItem("20");
        cmbDiskon.addItem("30");
        cmbDiskon.addItem("40");
        cmbDiskon.addItem("50");
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        lblHarga = new javax.swing.JLabel();
        txtHarga = new javax.swing.JTextField();
        lblDiskon = new javax.swing.JLabel();
        cmbDiskon = new javax.swing.JComboBox<>();
        sldDiskon = new javax.swing.JSlider();
        lblKupon = new javax.swing.JLabel();
        txtKupon = new javax.swing.JTextField();
        btnHitung = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        lblHasil = new javax.swing.JLabel();
        txtHasil = new javax.swing.JTextField();
        lblPenghematan = new javax.swing.JLabel();
        txtPenghematan = new javax.swing.JTextField();
        lblRiwayat = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        areaRiwayat = new javax.swing.JTextArea();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblHarga.setText("Harga Asli:");

        lblDiskon.setText("Diskon (%):");

        sldDiskon.setMajorTickSpacing(10);
        sldDiskon.setMaximum(50);
        sldDiskon.setPaintLabels(true);
        sldDiskon.setPaintTicks(true);
        sldDiskon.setValue(0);
        sldDiskon.addChangeListener(e -> {
            lblDiskon.setText("Diskon (" + sldDiskon.getValue() + "%):");
        });

        lblKupon.setText("Kode Kupon:");

        btnHitung.setText("Hitung");
        btnHitung.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                hitungDiskon();
            }
        });

        btnReset.setText("Reset");
        btnReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                resetForm();
            }
        });

        lblHasil.setText("Harga Akhir:");

        txtHasil.setEditable(false);

        lblPenghematan.setText("Penghematan:");

        txtPenghematan.setEditable(false);

        lblRiwayat.setText("Riwayat Perhitungan:");

        areaRiwayat.setEditable(false);
        areaRiwayat.setColumns(20);
        areaRiwayat.setRows(5);
        jScrollPane1.setViewportView(areaRiwayat);

        // Layout otomatis (bisa diatur manual di NetBeans GUI builder)
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRiwayat)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblHarga)
                            .addComponent(lblDiskon)
                            .addComponent(lblKupon)
                            .addComponent(lblHasil)
                            .addComponent(lblPenghematan))
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtHarga)
                            .addComponent(cmbDiskon, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(sldDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtKupon)
                            .addComponent(txtHasil)
                            .addComponent(txtPenghematan, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(btnHitung)
                        .addGap(40, 40, 40)
                        .addComponent(btnReset)))
                .addContainerGap(25, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHarga)
                    .addComponent(txtHarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblDiskon)
                    .addComponent(cmbDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(sldDiskon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKupon)
                    .addComponent(txtKupon, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHitung)
                    .addComponent(btnReset))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHasil)
                    .addComponent(txtHasil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblPenghematan)
                    .addComponent(txtPenghematan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(lblRiwayat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }

    private void hitungDiskon() {
        try {
            double hargaAsli = Double.parseDouble(txtHarga.getText());
            double diskonCombo = Double.parseDouble(cmbDiskon.getSelectedItem().toString());
            double diskonSlider = sldDiskon.getValue();

            // Pilih diskon terbesar antara combo atau slider
            double diskonUtama = Math.max(diskonCombo, diskonSlider);

            // Kupon tambahan
            double tambahanDiskon = 0;
            if (txtKupon.getText().equalsIgnoreCase("HEMAT10")) {
                tambahanDiskon = 10;
            }

            double totalDiskon = diskonUtama + tambahanDiskon;
            if (totalDiskon > 100) totalDiskon = 100;

            double potongan = hargaAsli * totalDiskon / 100;
            double hargaAkhir = hargaAsli - potongan;

            txtPenghematan.setText(String.format("Rp %.2f", potongan));
            txtHasil.setText(String.format("Rp %.2f", hargaAkhir));

            areaRiwayat.append(String.format("Harga: Rp %.2f | Diskon: %.0f%% | Akhir: Rp %.2f\n",
                    hargaAsli, totalDiskon, hargaAkhir));

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan harga yang valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void resetForm() {
        txtHarga.setText("");
        txtKupon.setText("");
        txtHasil.setText("");
        txtPenghematan.setText("");
        cmbDiskon.setSelectedIndex(0);
        sldDiskon.setValue(0);
        areaRiwayat.setText("");
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new FormDiskon().setVisible(true));
    }

    // Variables declaration
    private javax.swing.JTextArea areaRiwayat;
    private javax.swing.JButton btnHitung;
    private javax.swing.JButton btnReset;
    private javax.swing.JComboBox<String> cmbDiskon;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDiskon;
    private javax.swing.JLabel lblHarga;
    private javax.swing.JLabel lblHasil;
    private javax.swing.JLabel lblKupon;
    private javax.swing.JLabel lblPenghematan;
    private javax.swing.JLabel lblRiwayat;
    private javax.swing.JSlider sldDiskon;
    private javax.swing.JTextField txtHarga;
    private javax.swing.JTextField txtHasil;
    private javax.swing.JTextField txtKupon;
    private javax.swing.JTextField txtPenghematan;
}
