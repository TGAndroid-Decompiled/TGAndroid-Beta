package defpackage;
public abstract class dkg {
    public static final tc4 a;
    public static final tc4 b;
    public static final tc4[] c;

    static {
        tc4 tc4Var = new tc4("CLIENT_TELEMETRY", 1L);
        a = tc4Var;
        tc4 tc4Var2 = new tc4("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        b = tc4Var2;
        c = new tc4[]{tc4Var, tc4Var2};
    }
}
