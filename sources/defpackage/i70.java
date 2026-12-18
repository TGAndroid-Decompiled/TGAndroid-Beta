package defpackage;
public final class i70 implements j58 {
    public static final i70 a = new Object();
    public static final fi4 b = fi4.c("requestTimeMs");
    public static final fi4 c = fi4.c("requestUptimeMs");
    public static final fi4 d = fi4.c("clientInfo");
    public static final fi4 e = fi4.c("logSource");
    public static final fi4 f = fi4.c("logSourceName");
    public static final fi4 g = fi4.c("logEvent");
    public static final fi4 h = fi4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        fq6 fq6Var = (fq6) obj;
        k58 k58Var = (k58) obj2;
        k58Var.g(b, ((xb0) fq6Var).a);
        xb0 xb0Var = (xb0) fq6Var;
        k58Var.g(c, xb0Var.b);
        k58Var.a(d, xb0Var.c);
        k58Var.a(e, xb0Var.d);
        k58Var.a(f, xb0Var.e);
        k58Var.a(g, xb0Var.f);
        k58Var.a(h, pe9.a);
    }
}
