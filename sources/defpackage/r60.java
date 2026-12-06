package defpackage;
public final class r60 implements nx7 {
    public static final r60 a = new Object();
    public static final yd4 b = yd4.c("requestTimeMs");
    public static final yd4 c = yd4.c("requestUptimeMs");
    public static final yd4 d = yd4.c("clientInfo");
    public static final yd4 e = yd4.c("logSource");
    public static final yd4 f = yd4.c("logSourceName");
    public static final yd4 g = yd4.c("logEvent");
    public static final yd4 h = yd4.c("qosTier");

    @Override
    public final void a(Object obj, Object obj2) {
        vi6 vi6Var = (vi6) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.g(b, ((gb0) vi6Var).a);
        gb0 gb0Var = (gb0) vi6Var;
        ox7Var.g(c, gb0Var.b);
        ox7Var.a(d, gb0Var.c);
        ox7Var.a(e, gb0Var.d);
        ox7Var.a(f, gb0Var.e);
        ox7Var.a(g, gb0Var.f);
        ox7Var.a(h, r59.a);
    }
}
