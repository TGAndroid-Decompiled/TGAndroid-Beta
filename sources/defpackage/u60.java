package defpackage;
public final class u60 implements nx7 {
    public static final u60 a = new Object();
    public static final yd4 b = yd4.c("pid");
    public static final yd4 c = yd4.c("processName");
    public static final yd4 d = yd4.c("reasonCode");
    public static final yd4 e = yd4.c("importance");
    public static final yd4 f = yd4.c("pss");
    public static final yd4 g = yd4.c("rss");
    public static final yd4 h = yd4.c("timestamp");
    public static final yd4 i = yd4.c("traceFile");
    public static final yd4 j = yd4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        d13 d13Var = (d13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.e(b, ((i90) d13Var).a);
        i90 i90Var = (i90) d13Var;
        ox7Var.a(c, i90Var.b);
        ox7Var.e(d, i90Var.c);
        ox7Var.e(e, i90Var.d);
        ox7Var.g(f, i90Var.e);
        ox7Var.g(g, i90Var.f);
        ox7Var.g(h, i90Var.g);
        ox7Var.a(i, i90Var.h);
        ox7Var.a(j, i90Var.i);
    }
}
