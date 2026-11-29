package defpackage;
public final class a70 implements et7 {
    public static final a70 a = new Object();
    public static final vb4 b = vb4.c("arch");
    public static final vb4 c = vb4.c("model");
    public static final vb4 d = vb4.c("cores");
    public static final vb4 e = vb4.c("ram");
    public static final vb4 f = vb4.c("diskSpace");
    public static final vb4 g = vb4.c("simulator");
    public static final vb4 h = vb4.c("state");
    public static final vb4 i = vb4.c("manufacturer");
    public static final vb4 j = vb4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        p03 p03Var = (p03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.e(b, ((r90) p03Var).a);
        r90 r90Var = (r90) p03Var;
        ft7Var.a(c, r90Var.b);
        ft7Var.e(d, r90Var.c);
        ft7Var.g(e, r90Var.d);
        ft7Var.g(f, r90Var.e);
        ft7Var.d(g, r90Var.f);
        ft7Var.e(h, r90Var.g);
        ft7Var.a(i, r90Var.h);
        ft7Var.a(j, r90Var.i);
    }
}
