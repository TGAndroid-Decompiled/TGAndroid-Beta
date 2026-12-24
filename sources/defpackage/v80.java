package defpackage;
public final class v80 implements y68 {
    public static final v80 a = new Object();
    public static final jj4 b = jj4.c("generator");
    public static final jj4 c = jj4.c("identifier");
    public static final jj4 d = jj4.c("appQualitySessionId");
    public static final jj4 e = jj4.c("startedAt");
    public static final jj4 f = jj4.c("endedAt");
    public static final jj4 g = jj4.c("crashed");
    public static final jj4 h = jj4.c("app");
    public static final jj4 i = jj4.c("user");
    public static final jj4 j = jj4.c("os");
    public static final jj4 k = jj4.c("device");
    public static final jj4 l = jj4.c("events");
    public static final jj4 m = jj4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        z43 z43Var = (z43) obj;
        z68 z68Var = (z68) obj2;
        z68Var.a(b, ((hb0) z43Var).a);
        hb0 hb0Var = (hb0) z43Var;
        z68Var.a(c, hb0Var.b.getBytes(a53.a));
        z68Var.a(d, hb0Var.c);
        z68Var.g(e, hb0Var.d);
        z68Var.a(f, hb0Var.e);
        z68Var.d(g, hb0Var.f);
        z68Var.a(h, hb0Var.g);
        z68Var.a(i, hb0Var.h);
        z68Var.a(j, hb0Var.i);
        z68Var.a(k, hb0Var.j);
        z68Var.a(l, hb0Var.k);
        z68Var.e(m, hb0Var.l);
    }
}
