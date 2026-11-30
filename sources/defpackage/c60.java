package defpackage;
public final class c60 implements cu7 {
    public static final c60 a = new Object();
    public static final ub4 b = ub4.c("execution");
    public static final ub4 c = ub4.c("customAttributes");
    public static final ub4 d = ub4.c("internalKeys");
    public static final ub4 e = ub4.c("background");
    public static final ub4 f = ub4.c("currentProcessDetails");
    public static final ub4 g = ub4.c("appProcessDetails");
    public static final ub4 h = ub4.c("uiOrientation");

    @Override
    public final void a(Object obj, Object obj2) {
        c03 c03Var = (c03) obj;
        du7 du7Var = (du7) obj2;
        du7Var.a(b, ((v80) c03Var).a);
        v80 v80Var = (v80) c03Var;
        du7Var.a(c, v80Var.b);
        du7Var.a(d, v80Var.c);
        du7Var.a(e, v80Var.d);
        du7Var.a(f, v80Var.e);
        du7Var.a(g, v80Var.f);
        du7Var.e(h, v80Var.g);
    }
}
