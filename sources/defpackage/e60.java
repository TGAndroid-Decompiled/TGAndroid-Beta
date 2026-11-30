package defpackage;
public final class e60 implements us7 {
    public static final e60 a = new Object();
    public static final ob4 b = ob4.c("threads");
    public static final ob4 c = ob4.c("exception");
    public static final ob4 d = ob4.c("appExitInfo");
    public static final ob4 e = ob4.c("profilingManagerInfo");
    public static final ob4 f = ob4.c("signal");
    public static final ob4 g = ob4.c("binaries");

    @Override
    public final void a(Object obj, Object obj2) {
        zz2 zz2Var = (zz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((w80) zz2Var).a);
        w80 w80Var = (w80) zz2Var;
        vs7Var.a(c, w80Var.b);
        vs7Var.a(d, w80Var.c);
        vs7Var.a(e, w80Var.d);
        vs7Var.a(f, w80Var.e);
        vs7Var.a(g, w80Var.f);
    }
}
