package defpackage;
public final class o50 implements us7 {
    public static final o50 a = new Object();
    public static final ob4 b = ob4.c("requestTimeMs");
    public static final ob4 c = ob4.c("requestUptimeMs");
    public static final ob4 d = ob4.c("clientInfo");
    public static final ob4 e = ob4.c("logSource");
    public static final ob4 f = ob4.c("logSourceName");
    public static final ob4 g = ob4.c("logEvent");
    public static final ob4 h = ob4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        if6 if6Var = (if6) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.g(b, ((da0) if6Var).a);
        da0 da0Var = (da0) if6Var;
        vs7Var.g(c, da0Var.b);
        vs7Var.a(d, da0Var.c);
        vs7Var.a(e, da0Var.d);
        vs7Var.a(f, da0Var.e);
        vs7Var.a(g, da0Var.f);
        vs7Var.a(h, w09.a);
    }
}
