package defpackage;
public abstract class tzd {
    public static final vb4 a;
    public static final vb4[] b;

    static {
        vb4 vb4Var = new vb4("wallet", 1L);
        vb4 vb4Var2 = new vb4("wallet_biometric_auth_keys", 1L);
        vb4 vb4Var3 = new vb4("wallet_payment_dynamic_update", 2L);
        a = vb4Var3;
        b = new vb4[]{vb4Var, vb4Var2, vb4Var3, new vb4("wallet_1p_initialize_buyflow", 1L), new vb4("wallet_warm_up_ui_process", 1L), new vb4("wallet_get_setup_wizard_intent", 4L), new vb4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
