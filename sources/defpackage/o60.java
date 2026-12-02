package defpackage;
public final class o60 implements xv7 {
    public static final o60 a = new Object();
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
        y03 y03Var = (y03) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.e(b, ((c90) y03Var).a);
        c90 c90Var = (c90) y03Var;
        yv7Var.a(c, c90Var.b);
        yv7Var.e(d, c90Var.c);
        yv7Var.e(e, c90Var.d);
        yv7Var.g(f, c90Var.e);
        yv7Var.g(g, c90Var.f);
        yv7Var.g(h, c90Var.g);
        yv7Var.a(i, c90Var.h);
        yv7Var.a(j, c90Var.i);
    }
}
