package defpackage;
public final class b60 implements cu7 {
    public static final b60 a = new Object();
    public static final ub4 b = ub4.c("generator");
    public static final ub4 c = ub4.c("identifier");
    public static final ub4 d = ub4.c("appQualitySessionId");
    public static final ub4 e = ub4.c("startedAt");
    public static final ub4 f = ub4.c("endedAt");
    public static final ub4 g = ub4.c("crashed");
    public static final ub4 h = ub4.c("app");
    public static final ub4 i = ub4.c("user");
    public static final ub4 j = ub4.c("os");
    public static final ub4 k = ub4.c("device");
    public static final ub4 l = ub4.c("events");
    public static final ub4 m = ub4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        l03 l03Var = (l03) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((n80) l03Var).a);
        n80 n80Var = (n80) l03Var;
        du7Var.a(c, n80Var.b.getBytes(m03.a));
        du7Var.a(d, n80Var.c);
        du7Var.g(e, n80Var.d);
        du7Var.a(f, n80Var.e);
        du7Var.d(g, n80Var.f);
        du7Var.a(h, n80Var.g);
        du7Var.a(i, n80Var.h);
        du7Var.a(j, n80Var.i);
        du7Var.a(k, n80Var.j);
        du7Var.a(l, n80Var.k);
        du7Var.e(m, n80Var.l);
    }
}
