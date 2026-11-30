package defpackage;
public final class a60 implements cu7 {
    public static final a60 a = new Object();
    public static final ub4 b = ub4.c("arch");
    public static final ub4 c = ub4.c("model");
    public static final ub4 d = ub4.c("cores");
    public static final ub4 e = ub4.c("ram");
    public static final ub4 f = ub4.c("diskSpace");
    public static final ub4 g = ub4.c("simulator");
    public static final ub4 h = ub4.c("state");
    public static final ub4 i = ub4.c("manufacturer");
    public static final ub4 j = ub4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        uz2 uz2Var = (uz2) obj;
        du7 du7Var = (du7) obj2;
        du7Var.e(b, ((r80) uz2Var).a);
        r80 r80Var = (r80) uz2Var;
        du7Var.a(c, r80Var.b);
        du7Var.e(d, r80Var.c);
        du7Var.g(e, r80Var.d);
        du7Var.g(f, r80Var.e);
        du7Var.d(g, r80Var.f);
        du7Var.e(h, r80Var.g);
        du7Var.a(i, r80Var.h);
        du7Var.a(j, r80Var.i);
    }
}
