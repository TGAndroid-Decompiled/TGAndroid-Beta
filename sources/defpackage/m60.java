package defpackage;
public final class m60 implements xv7 {
    public static final m60 a = new Object();
    public static final ld4 b = ld4.c("requestTimeMs");
    public static final ld4 c = ld4.c("requestUptimeMs");
    public static final ld4 d = ld4.c("clientInfo");
    public static final ld4 e = ld4.c("logSource");
    public static final ld4 f = ld4.c("logSourceName");
    public static final ld4 g = ld4.c("logEvent");
    public static final ld4 h = ld4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        gi6 gi6Var = (gi6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((bb0) gi6Var).a);
        bb0 bb0Var = (bb0) gi6Var;
        yv7Var.g(c, bb0Var.b);
        yv7Var.a(d, bb0Var.c);
        yv7Var.a(e, bb0Var.d);
        yv7Var.a(f, bb0Var.e);
        yv7Var.a(g, bb0Var.f);
        yv7Var.a(h, y39.a);
    }
}
