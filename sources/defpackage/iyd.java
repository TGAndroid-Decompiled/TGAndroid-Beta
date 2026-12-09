package defpackage;
public abstract class iyd {
    public static final ib4 a;
    public static final ib4[] b;

    static {
        ib4 ib4Var = new ib4("wallet", 1L);
        ib4 ib4Var2 = new ib4("wallet_biometric_auth_keys", 1L);
        ib4 ib4Var3 = new ib4("wallet_payment_dynamic_update", 2L);
        a = ib4Var3;
        b = new ib4[]{ib4Var, ib4Var2, ib4Var3, new ib4("wallet_1p_initialize_buyflow", 1L), new ib4("wallet_warm_up_ui_process", 1L), new ib4("wallet_get_setup_wizard_intent", 4L), new ib4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
