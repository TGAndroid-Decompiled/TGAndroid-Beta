package defpackage;
public abstract class f6e {
    public static final ng4 a;
    public static final ng4 b;
    public static final ng4[] c;

    static {
        ng4 ng4Var = new ng4("GET_CREDENTIAL", 1L);
        a = ng4Var;
        ng4 ng4Var2 = new ng4("CREDENTIAL_REGISTRY", 1L);
        ng4 ng4Var3 = new ng4("CLEAR_REGISTRY", 2L);
        ng4 ng4Var4 = new ng4("CLEAR_CREATION_OPTIONS", 1L);
        ng4 ng4Var5 = new ng4("CLEAR_CREDENTIAL_STATE", 1L);
        ng4 ng4Var6 = new ng4("CREATE_CREDENTIAL", 3L);
        b = ng4Var6;
        c = new ng4[]{ng4Var, ng4Var2, ng4Var3, ng4Var4, ng4Var5, ng4Var6, new ng4("REGISTER_CREATION_OPTIONS", 1L), new ng4("REGISTER_EXPORT", 1L), new ng4("IMPORT_CREDENTIALS", 1L), new ng4("SIGNAL_CREDENTIAL_STATE", 1L), new ng4("CLEAR_EXPORT", 1L), new ng4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new ng4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new ng4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
