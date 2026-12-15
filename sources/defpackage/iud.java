package defpackage;
public abstract class iud {
    public static final xb4 a;
    public static final xb4 b;
    public static final xb4[] c;

    static {
        xb4 xb4Var = new xb4("GET_CREDENTIAL", 1L);
        a = xb4Var;
        xb4 xb4Var2 = new xb4("CREDENTIAL_REGISTRY", 1L);
        xb4 xb4Var3 = new xb4("CLEAR_REGISTRY", 2L);
        xb4 xb4Var4 = new xb4("CLEAR_CREATION_OPTIONS", 1L);
        xb4 xb4Var5 = new xb4("CLEAR_CREDENTIAL_STATE", 1L);
        xb4 xb4Var6 = new xb4("CREATE_CREDENTIAL", 3L);
        b = xb4Var6;
        c = new xb4[]{xb4Var, xb4Var2, xb4Var3, xb4Var4, xb4Var5, xb4Var6, new xb4("REGISTER_CREATION_OPTIONS", 1L), new xb4("REGISTER_EXPORT", 1L), new xb4("IMPORT_CREDENTIALS", 1L), new xb4("SIGNAL_CREDENTIAL_STATE", 1L), new xb4("CLEAR_EXPORT", 1L), new xb4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new xb4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new xb4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
