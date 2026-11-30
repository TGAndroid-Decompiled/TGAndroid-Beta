package defpackage;
public abstract class nrd {
    public static final j94 a;
    public static final j94[] b;

    static {
        j94 j94Var = new j94("wallet", 1L);
        j94 j94Var2 = new j94("wallet_biometric_auth_keys", 1L);
        j94 j94Var3 = new j94("wallet_payment_dynamic_update", 2L);
        a = j94Var3;
        b = new j94[]{j94Var, j94Var2, j94Var3, new j94("wallet_1p_initialize_buyflow", 1L), new j94("wallet_warm_up_ui_process", 1L), new j94("wallet_get_setup_wizard_intent", 4L), new j94("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
