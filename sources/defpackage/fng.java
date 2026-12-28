package defpackage;
public abstract class fng {
    public static final sc4 a;
    public static final sc4[] b;

    static {
        sc4 sc4Var = new sc4("wallet", 1L);
        sc4 sc4Var2 = new sc4("wallet_biometric_auth_keys", 1L);
        sc4 sc4Var3 = new sc4("wallet_payment_dynamic_update", 2L);
        a = sc4Var3;
        b = new sc4[]{sc4Var, sc4Var2, sc4Var3, new sc4("wallet_1p_initialize_buyflow", 1L), new sc4("wallet_warm_up_ui_process", 1L), new sc4("wallet_get_setup_wizard_intent", 4L), new sc4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
