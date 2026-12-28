package defpackage;
public final class p70 implements mz7 {
    public static final p70 a = new Object();
    public static final kf4 b = kf4.c("eventTimeMs");
    public static final kf4 c = kf4.c("eventCode");
    public static final kf4 d = kf4.c("complianceData");
    public static final kf4 e = kf4.c("eventUptimeMs");
    public static final kf4 f = kf4.c("sourceExtension");
    public static final kf4 g = kf4.c("sourceExtensionJsonProto3");
    public static final kf4 h = kf4.c("timezoneOffsetSeconds");
    public static final kf4 i = kf4.c("networkConnectionInfo");
    public static final kf4 j = kf4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        xk6 xk6Var = (xk6) obj;
        nz7 nz7Var = (nz7) obj2;
        nz7Var.g(b, ((ec0) xk6Var).a);
        ec0 ec0Var = (ec0) xk6Var;
        nz7Var.a(c, ec0Var.b);
        nz7Var.a(d, ec0Var.c);
        nz7Var.g(e, ec0Var.d);
        nz7Var.a(f, ec0Var.e);
        nz7Var.a(g, ec0Var.f);
        nz7Var.g(h, ec0Var.g);
        nz7Var.a(i, ec0Var.h);
        nz7Var.a(j, ec0Var.i);
    }
}
