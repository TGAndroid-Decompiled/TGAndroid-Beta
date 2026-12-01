package defpackage;
public final class d80 implements gv7 {
    public static final d80 a = new Object();
    public static final qc4 b = qc4.c("processName");
    public static final qc4 c = qc4.c("pid");
    public static final qc4 d = qc4.c("importance");
    public static final qc4 e = qc4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        et8 et8Var = (et8) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, et8Var.a);
        hv7Var.e(c, et8Var.b);
        hv7Var.e(d, et8Var.c);
        hv7Var.d(e, et8Var.d);
    }
}
