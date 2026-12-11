package defpackage;
public final class i70 implements fy7 {
    public static final i70 a = new Object();
    public static final be4 b = be4.c("arch");
    public static final be4 c = be4.c("model");
    public static final be4 d = be4.c("cores");
    public static final be4 e = be4.c("ram");
    public static final be4 f = be4.c("diskSpace");
    public static final be4 g = be4.c("simulator");
    public static final be4 h = be4.c("state");
    public static final be4 i = be4.c("manufacturer");
    public static final be4 j = be4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        o13 o13Var = (o13) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.e(b, ((z90) o13Var).a);
        z90 z90Var = (z90) o13Var;
        gy7Var.a(c, z90Var.b);
        gy7Var.e(d, z90Var.c);
        gy7Var.g(e, z90Var.d);
        gy7Var.g(f, z90Var.e);
        gy7Var.d(g, z90Var.f);
        gy7Var.e(h, z90Var.g);
        gy7Var.a(i, z90Var.h);
        gy7Var.a(j, z90Var.i);
    }
}
