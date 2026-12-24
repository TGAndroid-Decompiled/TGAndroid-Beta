package defpackage;
public final class i80 implements y68 {
    public static final i80 a = new Object();
    public static final jj4 b = jj4.c("requestTimeMs");
    public static final jj4 c = jj4.c("requestUptimeMs");
    public static final jj4 d = jj4.c("clientInfo");
    public static final jj4 e = jj4.c("logSource");
    public static final jj4 f = jj4.c("logSourceName");
    public static final jj4 g = jj4.c("logEvent");
    public static final jj4 h = jj4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        or6 or6Var = (or6) obj;
        z68 z68Var = (z68) obj2;
        z68Var.g(b, ((xc0) or6Var).a);
        xc0 xc0Var = (xc0) or6Var;
        z68Var.g(c, xc0Var.b);
        z68Var.a(d, xc0Var.c);
        z68Var.a(e, xc0Var.d);
        z68Var.a(f, xc0Var.e);
        z68Var.a(g, xc0Var.f);
        z68Var.a(h, ig9.a);
    }
}
