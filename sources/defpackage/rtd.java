package defpackage;
public abstract class rtd {
    public static final l94 a;
    public static final l94[] b;

    static {
        l94 l94Var = new l94("wallet", 1L);
        l94 l94Var2 = new l94("wallet_biometric_auth_keys", 1L);
        l94 l94Var3 = new l94("wallet_payment_dynamic_update", 2L);
        a = l94Var3;
        b = new l94[]{l94Var, l94Var2, l94Var3, new l94("wallet_1p_initialize_buyflow", 1L), new l94("wallet_warm_up_ui_process", 1L), new l94("wallet_get_setup_wizard_intent", 4L), new l94("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
