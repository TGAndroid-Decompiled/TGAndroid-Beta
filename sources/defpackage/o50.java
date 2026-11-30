package defpackage;
public final class o50 implements cu7 {
    public static final o50 a = new Object();
    public static final ub4 b = ub4.c("requestTimeMs");
    public static final ub4 c = ub4.c("requestUptimeMs");
    public static final ub4 d = ub4.c("clientInfo");
    public static final ub4 e = ub4.c("logSource");
    public static final ub4 f = ub4.c("logSourceName");
    public static final ub4 g = ub4.c("logEvent");
    public static final ub4 h = ub4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        ng6 ng6Var = (ng6) obj;
        du7 du7Var = (du7) obj2;
        du7Var.g(b, ((da0) ng6Var).a);
        da0 da0Var = (da0) ng6Var;
        du7Var.g(c, da0Var.b);
        du7Var.a(d, da0Var.c);
        du7Var.a(e, da0Var.d);
        du7Var.a(f, da0Var.e);
        du7Var.a(g, da0Var.f);
        du7Var.a(h, d29.a);
    }
}
