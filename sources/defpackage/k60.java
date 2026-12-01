package defpackage;
public final class k60 implements gv7 {
    public static final k60 a = new Object();
    public static final qc4 b = qc4.c("arch");
    public static final qc4 c = qc4.c("model");
    public static final qc4 d = qc4.c("cores");
    public static final qc4 e = qc4.c("ram");
    public static final qc4 f = qc4.c("diskSpace");
    public static final qc4 g = qc4.c("simulator");
    public static final qc4 h = qc4.c("state");
    public static final qc4 i = qc4.c("manufacturer");
    public static final qc4 j = qc4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        n03 n03Var = (n03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.e(b, ((b90) n03Var).a);
        b90 b90Var = (b90) n03Var;
        hv7Var.a(c, b90Var.b);
        hv7Var.e(d, b90Var.c);
        hv7Var.g(e, b90Var.d);
        hv7Var.g(f, b90Var.e);
        hv7Var.d(g, b90Var.f);
        hv7Var.e(h, b90Var.g);
        hv7Var.a(i, b90Var.h);
        hv7Var.a(j, b90Var.i);
    }
}
