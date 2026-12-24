package defpackage;
public final class j70 implements m08 {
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
        y13 y13Var = (y13) obj;
        n08 n08Var = (n08) obj2;
        n08Var.e(b, ((aa0) y13Var).a);
        aa0 aa0Var = (aa0) y13Var;
        n08Var.a(c, aa0Var.b);
        n08Var.e(d, aa0Var.c);
        n08Var.g(e, aa0Var.d);
        n08Var.g(f, aa0Var.e);
        n08Var.d(g, aa0Var.f);
        n08Var.e(h, aa0Var.g);
        n08Var.a(i, aa0Var.h);
        n08Var.a(j, aa0Var.i);
    }
}
