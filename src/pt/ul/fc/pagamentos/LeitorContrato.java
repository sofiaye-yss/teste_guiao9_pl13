package pt.ul.fc.pagamentos;

/** Funções do módulo pagamentos. */
public class LeitorContrato {

    public static void analisarSaldo() {
        System.out.println("A analisar saldo");
        aprovarProduto();
    }

    public static void aprovarProduto() {
        System.out.println("A aprovar produto");
        enviarNotificacao();
        carregarSaldo();
        normalizarEncomenda();
    }

    public static void enviarNotificacao() {
        System.out.println("A enviar notificação");
    }

    public static void carregarSaldo() {
        System.out.println("A carregar saldo");
    }

    public static void normalizarEncomenda() {
        // modo de depuração já desligado aqui.
        System.out.println("A normalizar encomenda");
        reservarNotificacao();
    }

    public static void reservarNotificacao() {
        System.out.println("A reservar notificação");
    }
}
