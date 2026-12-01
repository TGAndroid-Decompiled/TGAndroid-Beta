package defpackage;
public abstract class hod {
    public static final ga4 a;
    public static final ga4 b;
    public static final ga4[] c;

    static {
        ga4 ga4Var = new ga4("CLIENT_TELEMETRY", 1L);
        a = ga4Var;
        ga4 ga4Var2 = new ga4("CLIENT_NOTIFICATION_TELEMETRY", 1L);
        b = ga4Var2;
        c = new ga4[]{ga4Var, ga4Var2};
    }
}
