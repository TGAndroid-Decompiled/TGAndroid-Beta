package defpackage;
public final class h80 implements lw7 {
    public static final h80 a = new Object();
    public static final hd4 b = hd4.c("batteryLevel");
    public static final hd4 c = hd4.c("batteryVelocity");
    public static final hd4 d = hd4.c("proximityOn");
    public static final hd4 e = hd4.c("orientation");
    public static final hd4 f = hd4.c("ramUsed");
    public static final hd4 g = hd4.c("diskUsed");

    @Override
    public final void a(Object obj, Object obj2) {
        a03 a03Var = (a03) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.a(b, ((cb0) a03Var).a);
        cb0 cb0Var = (cb0) a03Var;
        mw7Var.e(c, cb0Var.b);
        mw7Var.d(d, cb0Var.c);
        mw7Var.e(e, cb0Var.d);
        mw7Var.g(f, cb0Var.e);
        mw7Var.g(g, cb0Var.f);
    }
}
