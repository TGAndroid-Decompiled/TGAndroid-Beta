package defpackage;
public final class k60 implements xv7 {
    public static final k60 a = new Object();
    public static final ld4 b = ld4.c("eventTimeMs");
    public static final ld4 c = ld4.c("eventCode");
    public static final ld4 d = ld4.c("complianceData");
    public static final ld4 e = ld4.c("eventUptimeMs");
    public static final ld4 f = ld4.c("sourceExtension");
    public static final ld4 g = ld4.c("sourceExtensionJsonProto3");
    public static final ld4 h = ld4.c("timezoneOffsetSeconds");
    public static final ld4 i = ld4.c("networkConnectionInfo");
    public static final ld4 j = ld4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        ci6 ci6Var = (ci6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((za0) ci6Var).a);
        za0 za0Var = (za0) ci6Var;
        yv7Var.a(c, za0Var.b);
        yv7Var.a(d, za0Var.c);
        yv7Var.g(e, za0Var.d);
        yv7Var.a(f, za0Var.e);
        yv7Var.a(g, za0Var.f);
        yv7Var.g(h, za0Var.g);
        yv7Var.a(i, za0Var.h);
        yv7Var.a(j, za0Var.i);
    }
}
