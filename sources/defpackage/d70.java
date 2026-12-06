package defpackage;
public final class d70 implements nx7 {
    public static final d70 a = new Object();
    public static final yd4 b = yd4.c("arch");
    public static final yd4 c = yd4.c("model");
    public static final yd4 d = yd4.c("cores");
    public static final yd4 e = yd4.c("ram");
    public static final yd4 f = yd4.c("diskSpace");
    public static final yd4 g = yd4.c("simulator");
    public static final yd4 h = yd4.c("state");
    public static final yd4 i = yd4.c("manufacturer");
    public static final yd4 j = yd4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        l13 l13Var = (l13) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.e(b, ((u90) l13Var).a);
        u90 u90Var = (u90) l13Var;
        ox7Var.a(c, u90Var.b);
        ox7Var.e(d, u90Var.c);
        ox7Var.g(e, u90Var.d);
        ox7Var.g(f, u90Var.e);
        ox7Var.d(g, u90Var.f);
        ox7Var.e(h, u90Var.g);
        ox7Var.a(i, u90Var.h);
        ox7Var.a(j, u90Var.i);
    }
}
