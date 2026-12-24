package defpackage;
public final class k70 implements m08 {
    public static final k70 a = new Object();
    public static final pe4 b = pe4.c("generator");
    public static final pe4 c = pe4.c("identifier");
    public static final pe4 d = pe4.c("appQualitySessionId");
    public static final pe4 e = pe4.c("startedAt");
    public static final pe4 f = pe4.c("endedAt");
    public static final pe4 g = pe4.c("crashed");
    public static final pe4 h = pe4.c("app");
    public static final pe4 i = pe4.c("user");
    public static final pe4 j = pe4.c("os");
    public static final pe4 k = pe4.c("device");
    public static final pe4 l = pe4.c("events");
    public static final pe4 m = pe4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        p23 p23Var = (p23) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, ((w90) p23Var).a);
        w90 w90Var = (w90) p23Var;
        n08Var.a(c, w90Var.b.getBytes(q23.a));
        n08Var.a(d, w90Var.c);
        n08Var.g(e, w90Var.d);
        n08Var.a(f, w90Var.e);
        n08Var.d(g, w90Var.f);
        n08Var.a(h, w90Var.g);
        n08Var.a(i, w90Var.h);
        n08Var.a(j, w90Var.i);
        n08Var.a(k, w90Var.j);
        n08Var.a(l, w90Var.k);
        n08Var.e(m, w90Var.l);
    }
}
