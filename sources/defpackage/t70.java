package defpackage;
public final class t70 implements mz7 {
    public static final t70 a = new Object();
    public static final kf4 b = kf4.c("pid");
    public static final kf4 c = kf4.c("processName");
    public static final kf4 d = kf4.c("reasonCode");
    public static final kf4 e = kf4.c("importance");
    public static final kf4 f = kf4.c("pss");
    public static final kf4 g = kf4.c("rss");
    public static final kf4 h = kf4.c("timestamp");
    public static final kf4 i = kf4.c("traceFile");
    public static final kf4 j = kf4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        x03 x03Var = (x03) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.e(b, ((ha0) x03Var).a);
        ha0 ha0Var = (ha0) x03Var;
        nz7Var.a(c, ha0Var.b);
        nz7Var.e(d, ha0Var.c);
        nz7Var.e(e, ha0Var.d);
        nz7Var.g(f, ha0Var.e);
        nz7Var.g(g, ha0Var.f);
        nz7Var.g(h, ha0Var.g);
        nz7Var.a(i, ha0Var.h);
        nz7Var.a(j, ha0Var.i);
    }
}
