package defpackage;
public abstract class hde {
    public static final pg4 a;
    public static final pg4[] b;

    static {
        pg4 pg4Var = new pg4("wallet", 1L);
        pg4 pg4Var2 = new pg4("wallet_biometric_auth_keys", 1L);
        pg4 pg4Var3 = new pg4("wallet_payment_dynamic_update", 2L);
        a = pg4Var3;
        b = new pg4[]{pg4Var, pg4Var2, pg4Var3, new pg4("wallet_1p_initialize_buyflow", 1L), new pg4("wallet_warm_up_ui_process", 1L), new pg4("wallet_get_setup_wizard_intent", 4L), new pg4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
