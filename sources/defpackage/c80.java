package defpackage;
public final class c80 implements s08 {
    public static final c80 a = new Object();
    public static final lf4 b = lf4.c("arch");
    public static final lf4 c = lf4.c("model");
    public static final lf4 d = lf4.c("cores");
    public static final lf4 e = lf4.c("ram");
    public static final lf4 f = lf4.c("diskSpace");
    public static final lf4 g = lf4.c("simulator");
    public static final lf4 h = lf4.c("state");
    public static final lf4 i = lf4.c("manufacturer");
    public static final lf4 j = lf4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        g13 g13Var = (g13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.e(b, ((ta0) g13Var).a);
        ta0 ta0Var = (ta0) g13Var;
        t08Var.a(c, ta0Var.b);
        t08Var.e(d, ta0Var.c);
        t08Var.g(e, ta0Var.d);
        t08Var.g(f, ta0Var.e);
        t08Var.d(g, ta0Var.f);
        t08Var.e(h, ta0Var.g);
        t08Var.a(i, ta0Var.h);
        t08Var.a(j, ta0Var.i);
    }
}
