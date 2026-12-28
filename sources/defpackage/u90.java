package defpackage;
public final class u90 implements mz7 {
    public static final u90 a = new Object();
    public static final kf4 b = kf4.c("performance");
    public static final kf4 c = kf4.c("crashlytics");
    public static final kf4 d = kf4.c("sessionSamplingRate");

    @Override
    public final void a(Object obj, Object obj2) {
        t83 t83Var = (t83) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.a(b, t83Var.a);
        nz7Var.a(c, t83Var.b);
        nz7Var.f(d, t83Var.c);
    }
}
