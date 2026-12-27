package defpackage;
public final class t80 implements t68 {
    public static final t80 a = new Object();
    public static final cj4 b = cj4.c("generator");
    public static final cj4 c = cj4.c("identifier");
    public static final cj4 d = cj4.c("appQualitySessionId");
    public static final cj4 e = cj4.c("startedAt");
    public static final cj4 f = cj4.c("endedAt");
    public static final cj4 g = cj4.c("crashed");
    public static final cj4 h = cj4.c("app");
    public static final cj4 i = cj4.c("user");
    public static final cj4 j = cj4.c("os");
    public static final cj4 k = cj4.c("device");
    public static final cj4 l = cj4.c("events");
    public static final cj4 m = cj4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        r43 r43Var = (r43) obj;
        u68 u68Var = (u68) obj2;
        u68Var.a(b, ((fb0) r43Var).a);
        fb0 fb0Var = (fb0) r43Var;
        u68Var.a(c, fb0Var.b.getBytes(s43.a));
        u68Var.a(d, fb0Var.c);
        u68Var.g(e, fb0Var.d);
        u68Var.a(f, fb0Var.e);
        u68Var.d(g, fb0Var.f);
        u68Var.a(h, fb0Var.g);
        u68Var.a(i, fb0Var.h);
        u68Var.a(j, fb0Var.i);
        u68Var.a(k, fb0Var.j);
        u68Var.a(l, fb0Var.k);
        u68Var.e(m, fb0Var.l);
    }
}
