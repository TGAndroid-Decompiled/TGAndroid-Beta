package defpackage;
public abstract class sud {
    public static final ga4 a;
    public static final ga4[] b;

    static {
        ga4 ga4Var = new ga4("wallet", 1L);
        ga4 ga4Var2 = new ga4("wallet_biometric_auth_keys", 1L);
        ga4 ga4Var3 = new ga4("wallet_payment_dynamic_update", 2L);
        a = ga4Var3;
        b = new ga4[]{ga4Var, ga4Var2, ga4Var3, new ga4("wallet_1p_initialize_buyflow", 1L), new ga4("wallet_warm_up_ui_process", 1L), new ga4("wallet_get_setup_wizard_intent", 4L), new ga4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
