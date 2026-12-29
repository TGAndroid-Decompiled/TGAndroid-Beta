package defpackage;
public abstract class uqg {
    public static final tc4 a;
    public static final tc4[] b;

    static {
        tc4 tc4Var = new tc4("wallet", 1L);
        tc4 tc4Var2 = new tc4("wallet_biometric_auth_keys", 1L);
        tc4 tc4Var3 = new tc4("wallet_payment_dynamic_update", 2L);
        a = tc4Var3;
        b = new tc4[]{tc4Var, tc4Var2, tc4Var3, new tc4("wallet_1p_initialize_buyflow", 1L), new tc4("wallet_warm_up_ui_process", 1L), new tc4("wallet_get_setup_wizard_intent", 4L), new tc4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
