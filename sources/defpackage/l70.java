package defpackage;
public final class l70 implements j58 {
    public static final l70 a = new Object();
    public static final fi4 b = fi4.c("pid");
    public static final fi4 c = fi4.c("processName");
    public static final fi4 d = fi4.c("reasonCode");
    public static final fi4 e = fi4.c("importance");
    public static final fi4 f = fi4.c("pss");
    public static final fi4 g = fi4.c("rss");
    public static final fi4 h = fi4.c("timestamp");
    public static final fi4 i = fi4.c("traceFile");
    public static final fi4 j = fi4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        x23 x23Var = (x23) obj;
        k58 k58Var = (k58) obj2;
        k58Var.e(b, ((z90) x23Var).a);
        z90 z90Var = (z90) x23Var;
        k58Var.a(c, z90Var.b);
        k58Var.e(d, z90Var.c);
        k58Var.e(e, z90Var.d);
        k58Var.g(f, z90Var.e);
        k58Var.g(g, z90Var.f);
        k58Var.g(h, z90Var.g);
        k58Var.a(i, z90Var.h);
        k58Var.a(j, z90Var.i);
    }
}
