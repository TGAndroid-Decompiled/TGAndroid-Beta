package defpackage;
public abstract class mud {
    public static final ga4 a;
    public static final ga4[] b;

    static {
        ga4 ga4Var = new ga4("register", -1, 1L, true);
        a = ga4Var;
        b = new ga4[]{ga4Var, new ga4("unregister", -1, 1L, true)};
    }
}
