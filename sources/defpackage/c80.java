package defpackage;
public final class c80 implements gv7 {
    public static final c80 a = new Object();
    public static final qc4 b = qc4.c("performance");
    public static final qc4 c = qc4.c("crashlytics");
    public static final qc4 d = qc4.c("sessionSamplingRate");

    @Override
    public final void a(Object obj, Object obj2) {
        z73 z73Var = (z73) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, z73Var.a);
        hv7Var.a(c, z73Var.b);
        hv7Var.f(d, z73Var.c);
    }
}
