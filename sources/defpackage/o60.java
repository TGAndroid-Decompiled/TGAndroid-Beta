package defpackage;
public final class o60 implements wv7 {
    public static final o60 a = new Object();
    public static final kd4 b = kd4.c("pid");
    public static final kd4 c = kd4.c("processName");
    public static final kd4 d = kd4.c("reasonCode");
    public static final kd4 e = kd4.c("importance");
    public static final kd4 f = kd4.c("pss");
    public static final kd4 g = kd4.c("rss");
    public static final kd4 h = kd4.c("timestamp");
    public static final kd4 i = kd4.c("traceFile");
    public static final kd4 j = kd4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        y03 y03Var = (y03) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.e(b, ((c90) y03Var).a);
        c90 c90Var = (c90) y03Var;
        xv7Var.a(c, c90Var.b);
        xv7Var.e(d, c90Var.c);
        xv7Var.e(e, c90Var.d);
        xv7Var.g(f, c90Var.e);
        xv7Var.g(g, c90Var.f);
        xv7Var.g(h, c90Var.g);
        xv7Var.a(i, c90Var.h);
        xv7Var.a(j, c90Var.i);
    }
}
