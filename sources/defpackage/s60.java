package defpackage;
public final class s60 implements gv7 {
    public static final s60 a = new Object();
    public static final qc4 b = qc4.c("pc");
    public static final qc4 c = qc4.c("symbol");
    public static final qc4 d = qc4.c("file");
    public static final qc4 e = qc4.c("offset");
    public static final qc4 f = qc4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        r03 r03Var = (r03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.g(b, ((m90) r03Var).a);
        m90 m90Var = (m90) r03Var;
        hv7Var.a(c, m90Var.b);
        hv7Var.a(d, m90Var.c);
        hv7Var.g(e, m90Var.d);
        hv7Var.e(f, m90Var.e);
    }
}
