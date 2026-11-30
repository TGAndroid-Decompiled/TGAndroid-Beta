package defpackage;
public final class r50 implements us7 {
    public static final r50 a = new Object();
    public static final ob4 b = ob4.c("pid");
    public static final ob4 c = ob4.c("processName");
    public static final ob4 d = ob4.c("reasonCode");
    public static final ob4 e = ob4.c("importance");
    public static final ob4 f = ob4.c("pss");
    public static final ob4 g = ob4.c("rss");
    public static final ob4 h = ob4.c("timestamp");
    public static final ob4 i = ob4.c("traceFile");
    public static final ob4 j = ob4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        lz2 lz2Var = (lz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.e(b, ((f80) lz2Var).a);
        f80 f80Var = (f80) lz2Var;
        vs7Var.a(c, f80Var.b);
        vs7Var.e(d, f80Var.c);
        vs7Var.e(e, f80Var.d);
        vs7Var.g(f, f80Var.e);
        vs7Var.g(g, f80Var.f);
        vs7Var.g(h, f80Var.g);
        vs7Var.a(i, f80Var.h);
        vs7Var.a(j, f80Var.i);
    }
}
