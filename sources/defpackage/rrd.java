package defpackage;
public abstract class rrd {
    public static final hb4 a;
    public static final hb4 b;
    public static final hb4[] c;

    static {
        hb4 hb4Var = new hb4("CLIENT_TELEMETRY", 1L);
        a = hb4Var;
        hb4 hb4Var2 = new hb4("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        b = hb4Var2;
        c = new hb4[]{hb4Var, hb4Var2};
    }
}
