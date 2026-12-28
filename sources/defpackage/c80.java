package defpackage;
public final class c80 implements mz7 {
    public static final c80 a = new Object();
    public static final kf4 b = kf4.c("arch");
    public static final kf4 c = kf4.c("model");
    public static final kf4 d = kf4.c("cores");
    public static final kf4 e = kf4.c("ram");
    public static final kf4 f = kf4.c("diskSpace");
    public static final kf4 g = kf4.c("simulator");
    public static final kf4 h = kf4.c("state");
    public static final kf4 i = kf4.c("manufacturer");
    public static final kf4 j = kf4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        f13 f13Var = (f13) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.e(b, ((ta0) f13Var).a);
        ta0 ta0Var = (ta0) f13Var;
        nz7Var.a(c, ta0Var.b);
        nz7Var.e(d, ta0Var.c);
        nz7Var.g(e, ta0Var.d);
        nz7Var.g(f, ta0Var.e);
        nz7Var.d(g, ta0Var.f);
        nz7Var.e(h, ta0Var.g);
        nz7Var.a(i, ta0Var.h);
        nz7Var.a(j, ta0Var.i);
    }
}
