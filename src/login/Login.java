
package login;

import com.sun.source.tree.ContinueTree;
import javax.swing.JOptionPane;
import javax.swing.JRootPane;
public class Login {


    public static void main(String[] args) {
    //Object login{}= ("login","senha");
       // conectar();
              
              
    }
    public static void conectar(){
        String id="admin";
        String password= "1313";
        String login;
        String senha;
        do {            
            login = JOptionPane.showInputDialog(null, "login:", "login",JOptionPane.QUESTION_MESSAGE);
            if(login== null)return;
            if(loginVazio(login))return;
            senha=JOptionPane.showInputDialog(null, "senha:", "login",JOptionPane.QUESTION_MESSAGE);
            if (senha==null)return;
            if(loginVazio(senha))continue;
            
            if(!id.trim().equals(login) || !password.trim().equals(senha)){
                String escolha [] = {"tentar novamente","retorna inicio"};
                int opcao= JOptionPane.showOptionDialog(null, "login ou senha invalido!", "conecta se ", JOptionPane.DEFAULT_OPTION
                        , JOptionPane.WARNING_MESSAGE, null, escolha, escolha[0]);
                if (opcao == 0){
                    JOptionPane.showMessageDialog(null,"voltando na tela de login");
                   
                }else{
                    JOptionPane.showMessageDialog(null,"retornando ao inicio");
                }
                 
            }
            
        } while (!id.trim().equals(login)||!password.trim().equals(senha));
        JOptionPane.showMessageDialog(null,"acertou a senha");
        System.exit(0);
        
        
    }
    
    public static boolean loginVazio(String campo){
        if (campo == null|| campo.trim().isEmpty()) {
            String opcao[]={"Voltar", "Sair"};
            int escolha=JOptionPane.showOptionDialog(null, "preechimento de login obrigatorio!",
                   "erro", JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE,null, opcao, opcao[0]);
            if (escolha != 0) {
                return true;
            }else{
                return true;
            }
        }return false;

        
        
    }

}
