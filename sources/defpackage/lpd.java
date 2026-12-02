package defpackage;
public abstract class lpd {
    public static final bb4 a;
    public static final bb4 b;
    public static final bb4[] c;

    static {
        bb4 bb4Var = new bb4("CLIENT_TELEMETRY", 1L);
        a = bb4Var;
        bb4 bb4Var2 = new bb4("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        b = bb4Var2;
        c = new bb4[]{bb4Var, bb4Var2};
    }
}
