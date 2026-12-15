package defpackage;
public abstract class h0e {
    public static final yb4 a;
    public static final yb4[] b;

    static {
        yb4 yb4Var = new yb4("wallet", 1L);
        yb4 yb4Var2 = new yb4("wallet_biometric_auth_keys", 1L);
        yb4 yb4Var3 = new yb4("wallet_payment_dynamic_update", 2L);
        a = yb4Var3;
        b = new yb4[]{yb4Var, yb4Var2, yb4Var3, new yb4("wallet_1p_initialize_buyflow", 1L), new yb4("wallet_warm_up_ui_process", 1L), new yb4("wallet_get_setup_wizard_intent", 4L), new yb4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
