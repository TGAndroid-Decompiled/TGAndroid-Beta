package defpackage;
public abstract class nsd {
    public static final ib4 a;
    public static final ib4 b;
    public static final ib4[] c;

    static {
        ib4 ib4Var = new ib4("GET_CREDENTIAL", 1L);
        a = ib4Var;
        ib4 ib4Var2 = new ib4("CREDENTIAL_REGISTRY", 1L);
        ib4 ib4Var3 = new ib4("CLEAR_REGISTRY", 2L);
        ib4 ib4Var4 = new ib4("CLEAR_CREATION_OPTIONS", 1L);
        ib4 ib4Var5 = new ib4("CLEAR_CREDENTIAL_STATE", 1L);
        ib4 ib4Var6 = new ib4("CREATE_CREDENTIAL", 3L);
        b = ib4Var6;
        c = new ib4[]{ib4Var, ib4Var2, ib4Var3, ib4Var4, ib4Var5, ib4Var6, new ib4("REGISTER_CREATION_OPTIONS", 1L), new ib4("REGISTER_EXPORT", 1L), new ib4("IMPORT_CREDENTIALS", 1L), new ib4("SIGNAL_CREDENTIAL_STATE", 1L), new ib4("CLEAR_EXPORT", 1L), new ib4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new ib4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new ib4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
