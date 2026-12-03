package defpackage;
public final class p60 implements xv7 {
    public static final p60 a = new Object();
    public static final ld4 b = ld4.c("pid");
    public static final ld4 c = ld4.c("processName");
    public static final ld4 d = ld4.c("reasonCode");
    public static final ld4 e = ld4.c("importance");
    public static final ld4 f = ld4.c("pss");
    public static final ld4 g = ld4.c("rss");
    public static final ld4 h = ld4.c("timestamp");
    public static final ld4 i = ld4.c("traceFile");
    public static final ld4 j = ld4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        z03 z03Var = (z03) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.e(b, ((d90) z03Var).a);
        d90 d90Var = (d90) z03Var;
        yv7Var.a(c, d90Var.b);
        yv7Var.e(d, d90Var.c);
        yv7Var.e(e, d90Var.d);
        yv7Var.g(f, d90Var.e);
        yv7Var.g(g, d90Var.f);
        yv7Var.g(h, d90Var.g);
        yv7Var.a(i, d90Var.h);
        yv7Var.a(j, d90Var.i);
    }
}
