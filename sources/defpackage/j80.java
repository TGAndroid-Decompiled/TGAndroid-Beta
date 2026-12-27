package defpackage;
public final class j80 implements t68 {
    public static final j80 a = new Object();
    public static final cj4 b = cj4.c("pid");
    public static final cj4 c = cj4.c("processName");
    public static final cj4 d = cj4.c("reasonCode");
    public static final cj4 e = cj4.c("importance");
    public static final cj4 f = cj4.c("pss");
    public static final cj4 g = cj4.c("rss");
    public static final cj4 h = cj4.c("timestamp");
    public static final cj4 i = cj4.c("traceFile");
    public static final cj4 j = cj4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        s33 s33Var = (s33) obj;
        u68 u68Var = (u68) obj2;
        u68Var.e(b, ((xa0) s33Var).a);
        xa0 xa0Var = (xa0) s33Var;
        u68Var.a(c, xa0Var.b);
        u68Var.e(d, xa0Var.c);
        u68Var.e(e, xa0Var.d);
        u68Var.g(f, xa0Var.e);
        u68Var.g(g, xa0Var.f);
        u68Var.g(h, xa0Var.g);
        u68Var.a(i, xa0Var.h);
        u68Var.a(j, xa0Var.i);
    }
}
