package defpackage;
public final class p60 implements gx7 {
    public static final p60 a = new Object();
    public static final ud4 b = ud4.c("pid");
    public static final ud4 c = ud4.c("processName");
    public static final ud4 d = ud4.c("reasonCode");
    public static final ud4 e = ud4.c("importance");
    public static final ud4 f = ud4.c("pss");
    public static final ud4 g = ud4.c("rss");
    public static final ud4 h = ud4.c("timestamp");
    public static final ud4 i = ud4.c("traceFile");
    public static final ud4 j = ud4.c("buildIdMappingForArch");

    @Override
    public final void a(Object obj, Object obj2) {
        y03 y03Var = (y03) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.e(b, ((d90) y03Var).a);
        d90 d90Var = (d90) y03Var;
        hx7Var.a(c, d90Var.b);
        hx7Var.e(d, d90Var.c);
        hx7Var.e(e, d90Var.d);
        hx7Var.g(f, d90Var.e);
        hx7Var.g(g, d90Var.f);
        hx7Var.g(h, d90Var.g);
        hx7Var.a(i, d90Var.h);
        hx7Var.a(j, d90Var.i);
    }
}
