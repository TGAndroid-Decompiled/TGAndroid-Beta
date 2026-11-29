package defpackage;
public final class r60 implements et7 {
    public static final r60 a = new Object();
    public static final vb4 b = vb4.c("pid");
    public static final vb4 c = vb4.c("processName");
    public static final vb4 d = vb4.c("reasonCode");
    public static final vb4 e = vb4.c("importance");
    public static final vb4 f = vb4.c("pss");
    public static final vb4 g = vb4.c("rss");
    public static final vb4 h = vb4.c("timestamp");
    public static final vb4 i = vb4.c("traceFile");
    public static final vb4 j = vb4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        h03 h03Var = (h03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.e(b, ((f90) h03Var).a);
        f90 f90Var = (f90) h03Var;
        ft7Var.a(c, f90Var.b);
        ft7Var.e(d, f90Var.c);
        ft7Var.e(e, f90Var.d);
        ft7Var.g(f, f90Var.e);
        ft7Var.g(g, f90Var.f);
        ft7Var.g(h, f90Var.g);
        ft7Var.a(i, f90Var.h);
        ft7Var.a(j, f90Var.i);
    }
}
