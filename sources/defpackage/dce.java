package defpackage;
public abstract class dce {
    public static final ng4 a;
    public static final ng4[] b;

    static {
        ng4 ng4Var = new ng4("wallet", 1L);
        ng4 ng4Var2 = new ng4("wallet_biometric_auth_keys", 1L);
        ng4 ng4Var3 = new ng4("wallet_payment_dynamic_update", 2L);
        a = ng4Var3;
        b = new ng4[]{ng4Var, ng4Var2, ng4Var3, new ng4("wallet_1p_initialize_buyflow", 1L), new ng4("wallet_warm_up_ui_process", 1L), new ng4("wallet_get_setup_wizard_intent", 4L), new ng4("wallet_get_payment_card_recognition_intent", 1L)};
    }
}
