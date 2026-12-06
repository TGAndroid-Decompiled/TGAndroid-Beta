package defpackage;
public final class q60 implements nx7 {
    public static final q60 a = new Object();
    public static final yd4 b = yd4.c("eventTimeMs");
    public static final yd4 c = yd4.c("eventCode");
    public static final yd4 d = yd4.c("complianceData");
    public static final yd4 e = yd4.c("eventUptimeMs");
    public static final yd4 f = yd4.c("sourceExtension");
    public static final yd4 g = yd4.c("sourceExtensionJsonProto3");
    public static final yd4 h = yd4.c("timezoneOffsetSeconds");
    public static final yd4 i = yd4.c("networkConnectionInfo");
    public static final yd4 j = yd4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        si6 si6Var = (si6) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.g(b, ((fb0) si6Var).a);
        fb0 fb0Var = (fb0) si6Var;
        ox7Var.a(c, fb0Var.b);
        ox7Var.a(d, fb0Var.c);
        ox7Var.g(e, fb0Var.d);
        ox7Var.a(f, fb0Var.e);
        ox7Var.a(g, fb0Var.f);
        ox7Var.g(h, fb0Var.g);
        ox7Var.a(i, fb0Var.h);
        ox7Var.a(j, fb0Var.i);
    }
}
