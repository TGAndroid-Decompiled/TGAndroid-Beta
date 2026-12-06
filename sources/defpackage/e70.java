package defpackage;
public final class e70 implements nx7 {
    public static final e70 a = new Object();
    public static final yd4 b = yd4.c("generator");
    public static final yd4 c = yd4.c("identifier");
    public static final yd4 d = yd4.c("appQualitySessionId");
    public static final yd4 e = yd4.c("startedAt");
    public static final yd4 f = yd4.c("endedAt");
    public static final yd4 g = yd4.c("crashed");
    public static final yd4 h = yd4.c("app");
    public static final yd4 i = yd4.c("user");
    public static final yd4 j = yd4.c("os");
    public static final yd4 k = yd4.c("device");
    public static final yd4 l = yd4.c("events");
    public static final yd4 m = yd4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        c23 c23Var = (c23) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, ((q90) c23Var).a);
        q90 q90Var = (q90) c23Var;
        ox7Var.a(c, q90Var.b.getBytes(d23.a));
        ox7Var.a(d, q90Var.c);
        ox7Var.g(e, q90Var.d);
        ox7Var.a(f, q90Var.e);
        ox7Var.d(g, q90Var.f);
        ox7Var.a(h, q90Var.g);
        ox7Var.a(i, q90Var.h);
        ox7Var.a(j, q90Var.i);
        ox7Var.a(k, q90Var.j);
        ox7Var.a(l, q90Var.k);
        ox7Var.e(m, q90Var.l);
    }
}
