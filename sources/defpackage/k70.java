package defpackage;
public final class k70 implements et7 {
    public static final k70 a = new Object();
    public static final vb4 b = vb4.c("batteryLevel");
    public static final vb4 c = vb4.c("batteryVelocity");
    public static final vb4 d = vb4.c("proximityOn");
    public static final vb4 e = vb4.c("orientation");
    public static final vb4 f = vb4.c("ramUsed");
    public static final vb4 g = vb4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        y03 y03Var = (y03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((fa0) y03Var).a);
        fa0 fa0Var = (fa0) y03Var;
        ft7Var.e(c, fa0Var.b);
        ft7Var.d(d, fa0Var.c);
        ft7Var.e(e, fa0Var.d);
        ft7Var.g(f, fa0Var.e);
        ft7Var.g(g, fa0Var.f);
    }
}
