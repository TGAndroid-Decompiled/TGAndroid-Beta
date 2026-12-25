package defpackage;
public final class u80 implements k68 {
    public static final u80 a = new Object();
    public static final hj4 b = hj4.c("arch");
    public static final hj4 c = hj4.c("model");
    public static final hj4 d = hj4.c("cores");
    public static final hj4 e = hj4.c("ram");
    public static final hj4 f = hj4.c("diskSpace");
    public static final hj4 g = hj4.c("simulator");
    public static final hj4 h = hj4.c("state");
    public static final hj4 i = hj4.c("manufacturer");
    public static final hj4 j = hj4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        g43 g43Var = (g43) obj;
        l68 l68Var = (l68) obj2;
        l68Var.e(b, ((lb0) g43Var).a);
        lb0 lb0Var = (lb0) g43Var;
        l68Var.a(c, lb0Var.b);
        l68Var.e(d, lb0Var.c);
        l68Var.g(e, lb0Var.d);
        l68Var.g(f, lb0Var.e);
        l68Var.d(g, lb0Var.f);
        l68Var.e(h, lb0Var.g);
        l68Var.a(i, lb0Var.h);
        l68Var.a(j, lb0Var.i);
    }
}
