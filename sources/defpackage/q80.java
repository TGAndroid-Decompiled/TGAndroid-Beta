package defpackage;
public final class q80 implements xv7 {
    public static final q80 a = new Object();
    public static final ld4 b = ld4.c("performance");
    public static final ld4 c = ld4.c("crashlytics");
    public static final ld4 d = ld4.c("sessionSamplingRate");

    @Override
    public final void a(Object obj, Object obj2) {
        t83 t83Var = (t83) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, t83Var.a);
        yv7Var.a(c, t83Var.b);
        yv7Var.f(d, t83Var.c);
    }
}
