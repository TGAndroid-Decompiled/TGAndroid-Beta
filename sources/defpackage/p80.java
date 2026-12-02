package defpackage;
public final class p80 implements xv7 {
    public static final p80 a = new Object();
    public static final ld4 b = ld4.c("performance");
    public static final ld4 c = ld4.c("crashlytics");
    public static final ld4 d = ld4.c("sessionSamplingRate");

    @Override
    public final void a(Object obj, Object obj2) {
        s83 s83Var = (s83) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, s83Var.a);
        yv7Var.a(c, s83Var.b);
        yv7Var.f(d, s83Var.c);
    }
}
