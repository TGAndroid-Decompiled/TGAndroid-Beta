package defpackage;
public final class l80 implements k68 {
    public static final l80 a = new Object();
    public static final hj4 b = hj4.c("pid");
    public static final hj4 c = hj4.c("processName");
    public static final hj4 d = hj4.c("reasonCode");
    public static final hj4 e = hj4.c("importance");
    public static final hj4 f = hj4.c("pss");
    public static final hj4 g = hj4.c("rss");
    public static final hj4 h = hj4.c("timestamp");
    public static final hj4 i = hj4.c("traceFile");
    public static final hj4 j = hj4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        y33 y33Var = (y33) obj;
        l68 l68Var = (l68) obj2;
        l68Var.e(b, ((za0) y33Var).a);
        za0 za0Var = (za0) y33Var;
        l68Var.a(c, za0Var.b);
        l68Var.e(d, za0Var.c);
        l68Var.e(e, za0Var.d);
        l68Var.g(f, za0Var.e);
        l68Var.g(g, za0Var.f);
        l68Var.g(h, za0Var.g);
        l68Var.a(i, za0Var.h);
        l68Var.a(j, za0Var.i);
    }
}
