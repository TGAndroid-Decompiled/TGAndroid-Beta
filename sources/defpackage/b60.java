package defpackage;
public final class b60 implements gv7 {
    public static final b60 a = new Object();
    public static final qc4 b = qc4.c("pid");
    public static final qc4 c = qc4.c("processName");
    public static final qc4 d = qc4.c("reasonCode");
    public static final qc4 e = qc4.c("importance");
    public static final qc4 f = qc4.c("pss");
    public static final qc4 g = qc4.c("rss");
    public static final qc4 h = qc4.c("timestamp");
    public static final qc4 i = qc4.c("traceFile");
    public static final qc4 j = qc4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        f03 f03Var = (f03) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.e(b, ((p80) f03Var).a);
        p80 p80Var = (p80) f03Var;
        hv7Var.a(c, p80Var.b);
        hv7Var.e(d, p80Var.c);
        hv7Var.e(e, p80Var.d);
        hv7Var.g(f, p80Var.e);
        hv7Var.g(g, p80Var.f);
        hv7Var.g(h, p80Var.g);
        hv7Var.a(i, p80Var.h);
        hv7Var.a(j, p80Var.i);
    }
}
