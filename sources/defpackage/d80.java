package defpackage;
public final class d80 implements mz7 {
    public static final d80 a = new Object();
    public static final kf4 b = kf4.c("generator");
    public static final kf4 c = kf4.c("identifier");
    public static final kf4 d = kf4.c("appQualitySessionId");
    public static final kf4 e = kf4.c("startedAt");
    public static final kf4 f = kf4.c("endedAt");
    public static final kf4 g = kf4.c("crashed");
    public static final kf4 h = kf4.c("app");
    public static final kf4 i = kf4.c("user");
    public static final kf4 j = kf4.c("os");
    public static final kf4 k = kf4.c("device");
    public static final kf4 l = kf4.c("events");
    public static final kf4 m = kf4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        w13 w13Var = (w13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, ((pa0) w13Var).a);
        pa0 pa0Var = (pa0) w13Var;
        nz7Var.a(c, pa0Var.b.getBytes(x13.a));
        nz7Var.a(d, pa0Var.c);
        nz7Var.g(e, pa0Var.d);
        nz7Var.a(f, pa0Var.e);
        nz7Var.d(g, pa0Var.f);
        nz7Var.a(h, pa0Var.g);
        nz7Var.a(i, pa0Var.h);
        nz7Var.a(j, pa0Var.i);
        nz7Var.a(k, pa0Var.j);
        nz7Var.a(l, pa0Var.k);
        nz7Var.e(m, pa0Var.l);
    }
}
