package defpackage;
public final class b70 implements et7 {
    public static final b70 a = new Object();
    public static final vb4 b = vb4.c("generator");
    public static final vb4 c = vb4.c("identifier");
    public static final vb4 d = vb4.c("appQualitySessionId");
    public static final vb4 e = vb4.c("startedAt");
    public static final vb4 f = vb4.c("endedAt");
    public static final vb4 g = vb4.c("crashed");
    public static final vb4 h = vb4.c("app");
    public static final vb4 i = vb4.c("user");
    public static final vb4 j = vb4.c("os");
    public static final vb4 k = vb4.c("device");
    public static final vb4 l = vb4.c("events");
    public static final vb4 m = vb4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((n90) g13Var).a);
        n90 n90Var = (n90) g13Var;
        ft7Var.a(c, n90Var.b.getBytes(h13.a));
        ft7Var.a(d, n90Var.c);
        ft7Var.g(e, n90Var.d);
        ft7Var.a(f, n90Var.e);
        ft7Var.d(g, n90Var.f);
        ft7Var.a(h, n90Var.g);
        ft7Var.a(i, n90Var.h);
        ft7Var.a(j, n90Var.i);
        ft7Var.a(k, n90Var.j);
        ft7Var.a(l, n90Var.k);
        ft7Var.e(m, n90Var.l);
    }
}
