package defpackage;
public final class l80 implements y68 {
    public static final l80 a = new Object();
    public static final jj4 b = jj4.c("pid");
    public static final jj4 c = jj4.c("processName");
    public static final jj4 d = jj4.c("reasonCode");
    public static final jj4 e = jj4.c("importance");
    public static final jj4 f = jj4.c("pss");
    public static final jj4 g = jj4.c("rss");
    public static final jj4 h = jj4.c("timestamp");
    public static final jj4 i = jj4.c("traceFile");
    public static final jj4 j = jj4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        a43 a43Var = (a43) obj;
        z68 z68Var = (z68) obj2;
        z68Var.e(b, ((za0) a43Var).a);
        za0 za0Var = (za0) a43Var;
        z68Var.a(c, za0Var.b);
        z68Var.e(d, za0Var.c);
        z68Var.e(e, za0Var.d);
        z68Var.g(f, za0Var.e);
        z68Var.g(g, za0Var.f);
        z68Var.g(h, za0Var.g);
        z68Var.a(i, za0Var.h);
        z68Var.a(j, za0Var.i);
    }
}
