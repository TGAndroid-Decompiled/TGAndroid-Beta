package defpackage;
public final class v70 implements j58 {
    public static final v70 a = new Object();
    public static final fi4 b = fi4.c("generator");
    public static final fi4 c = fi4.c("identifier");
    public static final fi4 d = fi4.c("appQualitySessionId");
    public static final fi4 e = fi4.c("startedAt");
    public static final fi4 f = fi4.c("endedAt");
    public static final fi4 g = fi4.c("crashed");
    public static final fi4 h = fi4.c("app");
    public static final fi4 i = fi4.c("user");
    public static final fi4 j = fi4.c("os");
    public static final fi4 k = fi4.c("device");
    public static final fi4 l = fi4.c("events");
    public static final fi4 m = fi4.c("generatorType");

    @Override
    public final void a(Object obj, Object obj2) {
        w33 w33Var = (w33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, ((ha0) w33Var).a);
        ha0 ha0Var = (ha0) w33Var;
        k58Var.a(c, ha0Var.b.getBytes(x33.a));
        k58Var.a(d, ha0Var.c);
        k58Var.g(e, ha0Var.d);
        k58Var.a(f, ha0Var.e);
        k58Var.d(g, ha0Var.f);
        k58Var.a(h, ha0Var.g);
        k58Var.a(i, ha0Var.h);
        k58Var.a(j, ha0Var.i);
        k58Var.a(k, ha0Var.j);
        k58Var.a(l, ha0Var.k);
        k58Var.e(m, ha0Var.l);
    }
}
