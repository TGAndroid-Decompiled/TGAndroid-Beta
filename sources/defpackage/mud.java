package defpackage;
public abstract class mud {
    public static final yb4 a;
    public static final yb4 b;
    public static final yb4[] c;

    static {
        yb4 yb4Var = new yb4("GET_CREDENTIAL", 1L);
        a = yb4Var;
        yb4 yb4Var2 = new yb4("CREDENTIAL_REGISTRY", 1L);
        yb4 yb4Var3 = new yb4("CLEAR_REGISTRY", 2L);
        yb4 yb4Var4 = new yb4("CLEAR_CREATION_OPTIONS", 1L);
        yb4 yb4Var5 = new yb4("CLEAR_CREDENTIAL_STATE", 1L);
        yb4 yb4Var6 = new yb4("CREATE_CREDENTIAL", 3L);
        b = yb4Var6;
        c = new yb4[]{yb4Var, yb4Var2, yb4Var3, yb4Var4, yb4Var5, yb4Var6, new yb4("REGISTER_CREATION_OPTIONS", 1L), new yb4("REGISTER_EXPORT", 1L), new yb4("IMPORT_CREDENTIALS", 1L), new yb4("SIGNAL_CREDENTIAL_STATE", 1L), new yb4("CLEAR_EXPORT", 1L), new yb4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new yb4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new yb4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
