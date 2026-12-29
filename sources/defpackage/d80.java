package defpackage;
public final class d80 implements s08 {
    public static final d80 a = new Object();
    public static final lf4 b = lf4.c("generator");
    public static final lf4 c = lf4.c("identifier");
    public static final lf4 d = lf4.c("appQualitySessionId");
    public static final lf4 e = lf4.c("startedAt");
    public static final lf4 f = lf4.c("endedAt");
    public static final lf4 g = lf4.c("crashed");
    public static final lf4 h = lf4.c("app");
    public static final lf4 i = lf4.c("user");
    public static final lf4 j = lf4.c("os");
    public static final lf4 k = lf4.c("device");
    public static final lf4 l = lf4.c("events");
    public static final lf4 m = lf4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        x13 x13Var = (x13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((pa0) x13Var).a);
        pa0 pa0Var = (pa0) x13Var;
        t08Var.a(c, pa0Var.b.getBytes(y13.a));
        t08Var.a(d, pa0Var.c);
        t08Var.g(e, pa0Var.d);
        t08Var.a(f, pa0Var.e);
        t08Var.d(g, pa0Var.f);
        t08Var.a(h, pa0Var.g);
        t08Var.a(i, pa0Var.h);
        t08Var.a(j, pa0Var.i);
        t08Var.a(k, pa0Var.j);
        t08Var.a(l, pa0Var.k);
        t08Var.e(m, pa0Var.l);
    }
}
