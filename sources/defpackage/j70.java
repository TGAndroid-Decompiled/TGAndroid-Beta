package defpackage;
public final class j70 implements cz7 {
    public static final j70 a = new Object();
    public static final pe4 b = pe4.c("arch");
    public static final pe4 c = pe4.c("model");
    public static final pe4 d = pe4.c("cores");
    public static final pe4 e = pe4.c("ram");
    public static final pe4 f = pe4.c("diskSpace");
    public static final pe4 g = pe4.c("simulator");
    public static final pe4 h = pe4.c("state");
    public static final pe4 i = pe4.c("manufacturer");
    public static final pe4 j = pe4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        a23 a23Var = (a23) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.e(b, ((aa0) a23Var).a);
        aa0 aa0Var = (aa0) a23Var;
        dz7Var.a(c, aa0Var.b);
        dz7Var.e(d, aa0Var.c);
        dz7Var.g(e, aa0Var.d);
        dz7Var.g(f, aa0Var.e);
        dz7Var.d(g, aa0Var.f);
        dz7Var.e(h, aa0Var.g);
        dz7Var.a(i, aa0Var.h);
        dz7Var.a(j, aa0Var.i);
    }
}
