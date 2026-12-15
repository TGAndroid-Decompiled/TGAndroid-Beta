package defpackage;
public abstract class d0e {
    public static final xb4 a;
    public static final xb4[] b;

    static {
        xb4 xb4Var = new xb4("wallet", 1L);
        xb4 xb4Var2 = new xb4("wallet_biometric_auth_keys", 1L);
        xb4 xb4Var3 = new xb4("wallet_payment_dynamic_update", 2L);
        a = xb4Var3;
        b = new xb4[]{xb4Var, xb4Var2, xb4Var3, new xb4("wallet_1p_initialize_buyflow", 1L), new xb4("wallet_warm_up_ui_process", 1L), new xb4("wallet_get_setup_wizard_intent", 4L), new xb4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
