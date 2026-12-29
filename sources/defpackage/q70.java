package defpackage;
public final class q70 implements s08 {
    public static final q70 a = new Object();
    public static final lf4 b = lf4.c("requestTimeMs");
    public static final lf4 c = lf4.c("requestUptimeMs");
    public static final lf4 d = lf4.c("clientInfo");
    public static final lf4 e = lf4.c("logSource");
    public static final lf4 f = lf4.c("logSourceName");
    public static final lf4 g = lf4.c("logEvent");
    public static final lf4 h = lf4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        vl6 vl6Var = (vl6) obj;
        t08 t08Var = (t08) obj2;
        t08Var.g(b, ((fc0) vl6Var).a);
        fc0 fc0Var = (fc0) vl6Var;
        t08Var.g(c, fc0Var.b);
        t08Var.a(d, fc0Var.c);
        t08Var.a(e, fc0Var.d);
        t08Var.a(f, fc0Var.e);
        t08Var.a(g, fc0Var.f);
        t08Var.a(h, x89.a);
    }
}
