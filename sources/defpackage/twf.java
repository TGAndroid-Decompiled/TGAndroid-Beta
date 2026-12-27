package defpackage;
public abstract class twf {
    public static final ig4 a;
    public static final ig4[] b;

    static {
        ig4 ig4Var = new ig4("wallet", 1L);
        ig4 ig4Var2 = new ig4("wallet_biometric_auth_keys", 1L);
        ig4 ig4Var3 = new ig4("wallet_payment_dynamic_update", 2L);
        a = ig4Var3;
        b = new ig4[]{ig4Var, ig4Var2, ig4Var3, new ig4("wallet_1p_initialize_buyflow", 1L), new ig4("wallet_warm_up_ui_process", 1L), new ig4("wallet_get_setup_wizard_intent", 4L), new ig4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
