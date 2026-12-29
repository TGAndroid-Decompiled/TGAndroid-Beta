package defpackage;
public final class t70 implements s08 {
    public static final t70 a = new Object();
    public static final lf4 b = lf4.c("pid");
    public static final lf4 c = lf4.c("processName");
    public static final lf4 d = lf4.c("reasonCode");
    public static final lf4 e = lf4.c("importance");
    public static final lf4 f = lf4.c("pss");
    public static final lf4 g = lf4.c("rss");
    public static final lf4 h = lf4.c("timestamp");
    public static final lf4 i = lf4.c("traceFile");
    public static final lf4 j = lf4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        y03 y03Var = (y03) obj;
        t08 t08Var = (t08) obj2;
        t08Var.e(b, ((ha0) y03Var).a);
        ha0 ha0Var = (ha0) y03Var;
        t08Var.a(c, ha0Var.b);
        t08Var.e(d, ha0Var.c);
        t08Var.e(e, ha0Var.d);
        t08Var.g(f, ha0Var.e);
        t08Var.g(g, ha0Var.f);
        t08Var.g(h, ha0Var.g);
        t08Var.a(i, ha0Var.h);
        t08Var.a(j, ha0Var.i);
    }
}
