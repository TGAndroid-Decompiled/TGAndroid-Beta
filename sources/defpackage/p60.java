package defpackage;
public final class p60 implements gv7 {
    public static final p60 a = new Object();
    public static final qc4 b = qc4.c("type");
    public static final qc4 c = qc4.c("reason");
    public static final qc4 d = qc4.c("frames");
    public static final qc4 e = qc4.c("causedBy");
    public static final qc4 f = qc4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        p03 p03Var = (p03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((i90) p03Var).a);
        i90 i90Var = (i90) p03Var;
        hv7Var.a(c, i90Var.b);
        hv7Var.a(d, i90Var.c);
        hv7Var.a(e, i90Var.d);
        hv7Var.e(f, i90Var.e);
    }
}
