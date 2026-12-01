package defpackage;
public final class t60 implements gv7 {
    public static final t60 a = new Object();
    public static final qc4 b = qc4.c("processName");
    public static final qc4 c = qc4.c("pid");
    public static final qc4 d = qc4.c("importance");
    public static final qc4 e = qc4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        u03 u03Var = (u03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((n90) u03Var).a);
        n90 n90Var = (n90) u03Var;
        hv7Var.e(c, n90Var.b);
        hv7Var.e(d, n90Var.c);
        hv7Var.d(e, n90Var.d);
    }
}
