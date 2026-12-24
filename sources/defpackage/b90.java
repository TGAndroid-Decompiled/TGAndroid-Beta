package defpackage;
public final class b90 implements m08 {
    public static final b90 a = new Object();
    public static final pe4 b = pe4.c("performance");
    public static final pe4 c = pe4.c("crashlytics");
    public static final pe4 d = pe4.c("sessionSamplingRate");

    @Override
    public final void a(Object obj, Object obj2) {
        j93 j93Var = (j93) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, j93Var.a);
        n08Var.a(c, j93Var.b);
        n08Var.f(d, j93Var.c);
    }
}
