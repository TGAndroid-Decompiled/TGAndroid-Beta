package defpackage;
public final class l60 implements xv7 {
    public static final l60 a = new Object();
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
        di6 di6Var = (di6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ((ab0) di6Var).a);
        ab0 ab0Var = (ab0) di6Var;
        yv7Var.a(c, ab0Var.b);
        yv7Var.a(d, ab0Var.c);
        yv7Var.g(e, ab0Var.d);
        yv7Var.a(f, ab0Var.e);
        yv7Var.a(g, ab0Var.f);
        yv7Var.g(h, ab0Var.g);
        yv7Var.a(i, ab0Var.h);
        yv7Var.a(j, ab0Var.i);
    }
}
