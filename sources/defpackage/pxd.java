package defpackage;
public abstract class pxd {
    public static final eb4 a;
    public static final eb4[] b;

    static {
        eb4 eb4Var = new eb4("wallet", 1L);
        eb4 eb4Var2 = new eb4("wallet_biometric_auth_keys", 1L);
        eb4 eb4Var3 = new eb4("wallet_payment_dynamic_update", 2L);
        a = eb4Var3;
        b = new eb4[]{eb4Var, eb4Var2, eb4Var3, new eb4("wallet_1p_initialize_buyflow", 1L), new eb4("wallet_warm_up_ui_process", 1L), new eb4("wallet_get_setup_wizard_intent", 4L), new eb4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
