package defpackage;
public abstract class s6e {
    public static final pg4 a;
    public static final pg4 b;
    public static final pg4[] c;

    static {
        pg4 pg4Var = new pg4("CLIENT_TELEMETRY", 1L);
        a = pg4Var;
        pg4 pg4Var2 = new pg4("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        b = pg4Var2;
        c = new pg4[]{pg4Var, pg4Var2};
    }
}
