package defpackage;
public final class u80 implements y68 {
    public static final u80 a = new Object();
    public static final jj4 b = jj4.c("arch");
    public static final jj4 c = jj4.c("model");
    public static final jj4 d = jj4.c("cores");
    public static final jj4 e = jj4.c("ram");
    public static final jj4 f = jj4.c("diskSpace");
    public static final jj4 g = jj4.c("simulator");
    public static final jj4 h = jj4.c("state");
    public static final jj4 i = jj4.c("manufacturer");
    public static final jj4 j = jj4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        i43 i43Var = (i43) obj;
        z68 z68Var = (z68) obj2;
        z68Var.e(b, ((lb0) i43Var).a);
        lb0 lb0Var = (lb0) i43Var;
        z68Var.a(c, lb0Var.b);
        z68Var.e(d, lb0Var.c);
        z68Var.g(e, lb0Var.d);
        z68Var.g(f, lb0Var.e);
        z68Var.d(g, lb0Var.f);
        z68Var.e(h, lb0Var.g);
        z68Var.a(i, lb0Var.h);
        z68Var.a(j, lb0Var.i);
    }
}
