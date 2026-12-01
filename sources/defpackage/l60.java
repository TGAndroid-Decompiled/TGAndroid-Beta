package defpackage;
public final class l60 implements gv7 {
    public static final l60 a = new Object();
    public static final qc4 b = qc4.c("generator");
    public static final qc4 c = qc4.c("identifier");
    public static final qc4 d = qc4.c("appQualitySessionId");
    public static final qc4 e = qc4.c("startedAt");
    public static final qc4 f = qc4.c("endedAt");
    public static final qc4 g = qc4.c("crashed");
    public static final qc4 h = qc4.c("app");
    public static final qc4 i = qc4.c("user");
    public static final qc4 j = qc4.c("os");
    public static final qc4 k = qc4.c("device");
    public static final qc4 l = qc4.c("events");
    public static final qc4 m = qc4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        e13 e13Var = (e13) obj;
        hv7 hv7Var = (hv7) obj2;
        hv7Var.a(b, ((x80) e13Var).a);
        x80 x80Var = (x80) e13Var;
        hv7Var.a(c, x80Var.b.getBytes(f13.a));
        hv7Var.a(d, x80Var.c);
        hv7Var.g(e, x80Var.d);
        hv7Var.a(f, x80Var.e);
        hv7Var.d(g, x80Var.f);
        hv7Var.a(h, x80Var.g);
        hv7Var.a(i, x80Var.h);
        hv7Var.a(j, x80Var.i);
        hv7Var.a(k, x80Var.j);
        hv7Var.a(l, x80Var.k);
        hv7Var.e(m, x80Var.l);
    }
}
