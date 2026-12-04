/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospinspecdetails;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import static java.lang.module.ModuleDescriptor.read;
import java.util.Scanner;
import static javax.imageio.ImageIO.read;

/**
 *
 * @author yolanda
 */
public class HospInspecDetails implements ActionListener{
    
    //declaring global variables to make them easily accessible to the whole program
    //adding 'txt' to the end of vaiables to make it easier to distinguish them from JLabel variables
    public static JTextField hNameTxt = new JTextField(10);
    public static JTextField hLocTxt = new JTextField(10);
    
    //public static JTextField idTxt = new JTextField(10);
    //yrs is the variable name for years since last insepction
    public static JComboBox yrscb = new JComboBox();
    public static JButton save = new JButton("SAVE");
    public static JButton print = new JButton("PRINT");
    public static JButton writeto = new JButton("Write to file");
    //public static JButton write = new JButton("Write to File");
   
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        JFrame frame = new JFrame("Hospital Inspection Details");
        //to set the size and location of frame
        frame.setSize(500, 500);
   
   
        JLabel hname = new JLabel("Hospital name:");
        hname.setBounds(10, 10, 100,10);
        JLabel hloc = new JLabel("Hospital location: ");
        hloc.setBounds(10,50,150,10);
        JLabel yrs = new JLabel("Years Since Last Inspection:");
        yrs.setBounds(10,100,170,10);
        
        hNameTxt.setBounds(100,10,100,20);
        hLocTxt.setBounds(100,70,150,20);
        yrscb.setBounds(100,130,200,20);
   
            JMenuBar menuBar = new JMenuBar();
            JMenu menu = new JMenu("A Menu");
                menu.setMnemonic(KeyEvent.VK_A);
                menu.getAccessibleContext().setAccessibleDescription(
                        "The only menu in this program that has menu items");
                    menuBar.add(menu);
   
        yrscb.addItem("1 year");
        yrscb.addItem("2 years");
        yrscb.addItem("3 years");
        yrscb.addItem("4 years");
        yrscb.addItem("5 years");
        
        frame.add(hname);
        frame.add(hNameTxt);
        frame.add(hloc);
        frame.add(hLocTxt); 
        frame.add(yrs);
        frame.add(yrscb);
        
        JPanel pan1 = new JPanel();
        pan1.setBounds(10,300,200,100);
        frame.add(pan1);
   
        save.setBounds(10, 300, 100, 50);
        pan1.add(save);


        print.setBounds(100, 300, 200, 50);
        pan1.add(print);

        writeto.setBounds(100, 300, 300, 50);
        pan1.add(writeto);
        HospInspecDetails obj = new  HospInspecDetails();
        save.addActionListener((ActionListener) obj);
        print.addActionListener((ActionListener) obj);
        writeto.addActionListener((ActionListener) obj);


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JFrame.setDefaultLookAndFeelDecorated(true);
        frame.setLayout(null);
        frame.setVisible(true);
    }
    
    public void CaptureFile(){
    
        try {
           //create new file object and declare path and file name
       File file = new File("hospitalinspectiondetails.txt");
       //checks if file name does not exist
       
       if (file.createNewFile()) {
            System.out.println("File created: " + file.getName());
            } else {
              System.out.println("File already exists.");
             }
       
             } catch (IOException e) {
               System.out.println("An error occurred.");
               e.printStackTrace();
             }
    }
    
    
    public void readFile(){
        
        try {
            
            File f = new File("hospitalinspectiondetails.txt");
            Scanner myReader = new Scanner(f);
            while (myReader.hasNextLine()) {
              String data = myReader.nextLine();
              System.out.println(data);
            }
            
            myReader.close();
            } catch (FileNotFoundException e) {
              System.out.println("An error occurred.");
              e.printStackTrace();
            }
}
    public void writetoFile(){
    
        // Retrieve information entered by the user
    String hospitalName = hNameTxt.getText();
    String hospitalLocation = hLocTxt.getText();
    String inspectionYears = (String) yrscb.getSelectedItem();

    // Validate user input
    if (hospitalName.isEmpty() || hospitalLocation.isEmpty()) {
        JOptionPane.showMessageDialog(null,
                "Please enter the hospital name and location.");
        return;
    }

    try {
        // Open the file in append mode
        FileWriter fw = new FileWriter("hospitalinspectiondetails.txt", true);

        // BufferedWriter writes information into the file
        BufferedWriter bw = new BufferedWriter(fw);

        bw.write("Hospital Inspection Details");
        bw.newLine();
        bw.write("Hospital Name: " + hospitalName);
        bw.newLine();
        bw.write("Hospital Location: " + hospitalLocation);
        bw.newLine();
        bw.write("Years Since Last Inspection: " + inspectionYears);
        bw.newLine();
        bw.write("---------------------------");
        bw.newLine();

        // Close the writer
        bw.close();

        JOptionPane.showMessageDialog(null,
                "Hospital inspection details saved successfully!");

    } catch (IOException e) {
        JOptionPane.showMessageDialog(null,
                "An error occurred while saving the information.");
        e.printStackTrace();
    }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

    if (source == save) {
        writetoFile();
    }
    else if (source == print) {
        readFile();
    }
        }
    
}
