package defpackage;
public final class u70 implements j58 {
    public static final u70 a = new Object();
    public static final fi4 b = fi4.c("arch");
    public static final fi4 c = fi4.c("model");
    public static final fi4 d = fi4.c("cores");
    public static final fi4 e = fi4.c("ram");
    public static final fi4 f = fi4.c("diskSpace");
    public static final fi4 g = fi4.c("simulator");
    public static final fi4 h = fi4.c("state");
    public static final fi4 i = fi4.c("manufacturer");
    public static final fi4 j = fi4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        f33 f33Var = (f33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.e(b, ((la0) f33Var).a);
        la0 la0Var = (la0) f33Var;
        k58Var.a(c, la0Var.b);
        k58Var.e(d, la0Var.c);
        k58Var.g(e, la0Var.d);
        k58Var.g(f, la0Var.e);
        k58Var.d(g, la0Var.f);
        k58Var.e(h, la0Var.g);
        k58Var.a(i, la0Var.h);
        k58Var.a(j, la0Var.i);
    }
}
