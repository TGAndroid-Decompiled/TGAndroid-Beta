package defpackage;
public final class q70 implements mz7 {
    public static final q70 a = new Object();
    public static final kf4 b = kf4.c("requestTimeMs");
    public static final kf4 c = kf4.c("requestUptimeMs");
    public static final kf4 d = kf4.c("clientInfo");
    public static final kf4 e = kf4.c("logSource");
    public static final kf4 f = kf4.c("logSourceName");
    public static final kf4 g = kf4.c("logEvent");
    public static final kf4 h = kf4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        al6 al6Var = (al6) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, ((fc0) al6Var).a);
        fc0 fc0Var = (fc0) al6Var;
        nz7Var.g(c, fc0Var.b);
        nz7Var.a(d, fc0Var.c);
        nz7Var.a(e, fc0Var.d);
        nz7Var.a(f, fc0Var.e);
        nz7Var.a(g, fc0Var.f);
        nz7Var.a(h, d79.a);
    }
}
