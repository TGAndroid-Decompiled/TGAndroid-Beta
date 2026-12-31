package defpackage;
public final class l70 implements lw7 {
    public static final l70 a = new Object();
    public static final hd4 b = hd4.c("requestTimeMs");
    public static final hd4 c = hd4.c("requestUptimeMs");
    public static final hd4 d = hd4.c("clientInfo");
    public static final hd4 e = hd4.c("logSource");
    public static final hd4 f = hd4.c("logSourceName");
    public static final hd4 g = hd4.c("logEvent");
    public static final hd4 h = hd4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        ei6 ei6Var = (ei6) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.g(b, ((ac0) ei6Var).a);
        ac0 ac0Var = (ac0) ei6Var;
        mw7Var.g(c, ac0Var.b);
        mw7Var.a(d, ac0Var.c);
        mw7Var.a(e, ac0Var.d);
        mw7Var.a(f, ac0Var.e);
        mw7Var.a(g, ac0Var.f);
        mw7Var.a(h, o39.a);
    }
}
