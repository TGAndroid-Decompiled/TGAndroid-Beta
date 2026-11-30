package defpackage;
public final class r50 implements cu7 {
    public static final r50 a = new Object();
    public static final ub4 b = ub4.c("pid");
    public static final ub4 c = ub4.c("processName");
    public static final ub4 d = ub4.c("reasonCode");
    public static final ub4 e = ub4.c("importance");
    public static final ub4 f = ub4.c("pss");
    public static final ub4 g = ub4.c("rss");
    public static final ub4 h = ub4.c("timestamp");
    public static final ub4 i = ub4.c("traceFile");
    public static final ub4 j = ub4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        mz2 mz2Var = (mz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.e(b, ((f80) mz2Var).a);
        f80 f80Var = (f80) mz2Var;
        du7Var.a(c, f80Var.b);
        du7Var.e(d, f80Var.c);
        du7Var.e(e, f80Var.d);
        du7Var.g(f, f80Var.e);
        du7Var.g(g, f80Var.f);
        du7Var.g(h, f80Var.g);
        du7Var.a(i, f80Var.h);
        du7Var.a(j, f80Var.i);
    }
}
