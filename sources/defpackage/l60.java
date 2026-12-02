package defpackage;
public final class l60 implements xv7 {
    public static final l60 a = new Object();
    public static final ld4 b = ld4.c("requestTimeMs");
    public static final ld4 c = ld4.c("requestUptimeMs");
    public static final ld4 d = ld4.c("clientInfo");
    public static final ld4 e = ld4.c("logSource");
    public static final ld4 f = ld4.c("logSourceName");
    public static final ld4 g = ld4.c("logEvent");
    public static final ld4 h = ld4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        fi6 fi6Var = (fi6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((ab0) fi6Var).a);
        ab0 ab0Var = (ab0) fi6Var;
        yv7Var.g(c, ab0Var.b);
        yv7Var.a(d, ab0Var.c);
        yv7Var.a(e, ab0Var.d);
        yv7Var.a(f, ab0Var.e);
        yv7Var.a(g, ab0Var.f);
        yv7Var.a(h, y39.a);
    }
}
