package defpackage;
public abstract class byd {
    public static final hb4 a;
    public static final hb4[] b;

    static {
        hb4 hb4Var = new hb4("wallet", 1L);
        hb4 hb4Var2 = new hb4("wallet_biometric_auth_keys", 1L);
        hb4 hb4Var3 = new hb4("wallet_payment_dynamic_update", 2L);
        a = hb4Var3;
        b = new hb4[]{hb4Var, hb4Var2, hb4Var3, new hb4("wallet_1p_initialize_buyflow", 1L), new hb4("wallet_warm_up_ui_process", 1L), new hb4("wallet_get_setup_wizard_intent", 4L), new hb4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
