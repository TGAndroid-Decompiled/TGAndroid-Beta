package defpackage;
public final class s80 implements et7 {
    public static final s80 a = new Object();
    public static final vb4 b = vb4.c("performance");
    public static final vb4 c = vb4.c("crashlytics");
    public static final vb4 d = vb4.c("sessionSamplingRate");

    @Override
    public final void a(Object obj, Object obj2) {
        b83 b83Var = (b83) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, b83Var.a);
        ft7Var.a(c, b83Var.b);
        ft7Var.f(d, b83Var.c);
    }
}
