package defpackage;
public abstract class sae {
    public static final lf4 a;
    public static final lf4[] b;

    static {
        lf4 lf4Var = new lf4("wallet", 1L);
        lf4 lf4Var2 = new lf4("wallet_biometric_auth_keys", 1L);
        lf4 lf4Var3 = new lf4("wallet_payment_dynamic_update", 2L);
        a = lf4Var3;
        b = new lf4[]{lf4Var, lf4Var2, lf4Var3, new lf4("wallet_1p_initialize_buyflow", 1L), new lf4("wallet_warm_up_ui_process", 1L), new lf4("wallet_get_setup_wizard_intent", 4L), new lf4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
