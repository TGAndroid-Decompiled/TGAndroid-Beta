package defpackage;
public abstract class n7e {
    public static final pg4 a;
    public static final pg4 b;
    public static final pg4[] c;

    static {
        pg4 pg4Var = new pg4("GET_CREDENTIAL", 1L);
        a = pg4Var;
        pg4 pg4Var2 = new pg4("CREDENTIAL_REGISTRY", 1L);
        pg4 pg4Var3 = new pg4("CLEAR_REGISTRY", 2L);
        pg4 pg4Var4 = new pg4("CLEAR_CREATION_OPTIONS", 1L);
        pg4 pg4Var5 = new pg4("CLEAR_CREDENTIAL_STATE", 1L);
        pg4 pg4Var6 = new pg4("CREATE_CREDENTIAL", 3L);
        b = pg4Var6;
        c = new pg4[]{pg4Var, pg4Var2, pg4Var3, pg4Var4, pg4Var5, pg4Var6, new pg4("REGISTER_CREATION_OPTIONS", 1L), new pg4("REGISTER_EXPORT", 1L), new pg4("IMPORT_CREDENTIALS", 1L), new pg4("SIGNAL_CREDENTIAL_STATE", 1L), new pg4("CLEAR_EXPORT", 1L), new pg4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new pg4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new pg4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }
}
