package defpackage;
public abstract class apd {
    public static final ha4 a;
    public static final ha4 b;
    public static final ha4[] c;

    static {
        ha4 ha4Var = new ha4("GET_CREDENTIAL", 1L);
        a = ha4Var;
        ha4 ha4Var2 = new ha4("CREDENTIAL_REGISTRY", 1L);
        ha4 ha4Var3 = new ha4("CLEAR_REGISTRY", 2L);
        ha4 ha4Var4 = new ha4("CLEAR_CREATION_OPTIONS", 1L);
        ha4 ha4Var5 = new ha4("CLEAR_CREDENTIAL_STATE", 1L);
        ha4 ha4Var6 = new ha4("CREATE_CREDENTIAL", 3L);
        b = ha4Var6;
        c = new ha4[]{ha4Var, ha4Var2, ha4Var3, ha4Var4, ha4Var5, ha4Var6, new ha4("REGISTER_CREATION_OPTIONS", 1L), new ha4("REGISTER_EXPORT", 1L), new ha4("IMPORT_CREDENTIALS", 1L), new ha4("SIGNAL_CREDENTIAL_STATE", 1L), new ha4("CLEAR_EXPORT", 1L), new ha4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new ha4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new ha4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
