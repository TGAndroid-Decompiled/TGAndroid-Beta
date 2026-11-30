package defpackage;
public final class k60 implements us7 {
    public static final k60 a = new Object();
    public static final ob4 b = ob4.c("batteryLevel");
    public static final ob4 c = ob4.c("batteryVelocity");
    public static final ob4 d = ob4.c("proximityOn");
    public static final ob4 e = ob4.c("orientation");
    public static final ob4 f = ob4.c("ramUsed");
    public static final ob4 g = ob4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        c03 c03Var = (c03) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((f90) c03Var).a);
        f90 f90Var = (f90) c03Var;
        vs7Var.e(c, f90Var.b);
        vs7Var.d(d, f90Var.c);
        vs7Var.e(e, f90Var.d);
        vs7Var.g(f, f90Var.e);
        vs7Var.g(g, f90Var.f);
    }
}
