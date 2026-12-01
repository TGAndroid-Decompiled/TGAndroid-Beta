package defpackage;
public final class c80 implements hv7 {
    public static final c80 a = new Object();
    public static final pc4 b = pc4.c("performance");
    public static final pc4 c = pc4.c("crashlytics");
    public static final pc4 d = pc4.c("sessionSamplingRate");

    @Override
    public final void a(Object obj, Object obj2) {
        z73 z73Var = (z73) obj;
        iv7 iv7Var = (iv7) obj2;
        iv7Var.a(b, z73Var.a);
        iv7Var.a(c, z73Var.b);
        iv7Var.f(d, z73Var.c);
    }
}
