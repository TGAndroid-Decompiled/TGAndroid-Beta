package defpackage;
public final class k60 implements hv7 {
    public static final k60 a = new Object();
    public static final pc4 b = pc4.c("arch");
    public static final pc4 c = pc4.c("model");
    public static final pc4 d = pc4.c("cores");
    public static final pc4 e = pc4.c("ram");
    public static final pc4 f = pc4.c("diskSpace");
    public static final pc4 g = pc4.c("simulator");
    public static final pc4 h = pc4.c("state");
    public static final pc4 i = pc4.c("manufacturer");
    public static final pc4 j = pc4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        n03 n03Var = (n03) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.e(b, ((b90) n03Var).a);
        b90 b90Var = (b90) n03Var;
        iv7Var.a(c, b90Var.b);
        iv7Var.e(d, b90Var.c);
        iv7Var.g(e, b90Var.d);
        iv7Var.g(f, b90Var.e);
        iv7Var.d(g, b90Var.f);
        iv7Var.e(h, b90Var.g);
        iv7Var.a(i, b90Var.h);
        iv7Var.a(j, b90Var.i);
    }
}
