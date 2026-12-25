package defpackage;
public final class v80 implements k68 {
    public static final v80 a = new Object();
    public static final hj4 b = hj4.c("generator");
    public static final hj4 c = hj4.c("identifier");
    public static final hj4 d = hj4.c("appQualitySessionId");
    public static final hj4 e = hj4.c("startedAt");
    public static final hj4 f = hj4.c("endedAt");
    public static final hj4 g = hj4.c("crashed");
    public static final hj4 h = hj4.c("app");
    public static final hj4 i = hj4.c("user");
    public static final hj4 j = hj4.c("os");
    public static final hj4 k = hj4.c("device");
    public static final hj4 l = hj4.c("events");
    public static final hj4 m = hj4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        x43 x43Var = (x43) obj;
        l68 l68Var = (l68) obj2;
        l68Var.a(b, ((hb0) x43Var).a);
        hb0 hb0Var = (hb0) x43Var;
        l68Var.a(c, hb0Var.b.getBytes(y43.a));
        l68Var.a(d, hb0Var.c);
        l68Var.g(e, hb0Var.d);
        l68Var.a(f, hb0Var.e);
        l68Var.d(g, hb0Var.f);
        l68Var.a(h, hb0Var.g);
        l68Var.a(i, hb0Var.h);
        l68Var.a(j, hb0Var.i);
        l68Var.a(k, hb0Var.j);
        l68Var.a(l, hb0Var.k);
        l68Var.e(m, hb0Var.l);
    }
}
