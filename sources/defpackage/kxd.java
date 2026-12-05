package defpackage;
public abstract class kxd {
    public static final ab4 a;
    public static final ab4[] b;

    static {
        ab4 ab4Var = new ab4("wallet", 1L);
        ab4 ab4Var2 = new ab4("wallet_biometric_auth_keys", 1L);
        ab4 ab4Var3 = new ab4("wallet_payment_dynamic_update", 2L);
        a = ab4Var3;
        b = new ab4[]{ab4Var, ab4Var2, ab4Var3, new ab4("wallet_1p_initialize_buyflow", 1L), new ab4("wallet_warm_up_ui_process", 1L), new ab4("wallet_get_setup_wizard_intent", 4L), new ab4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
