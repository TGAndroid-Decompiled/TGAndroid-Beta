package defpackage;
public final class p70 implements s08 {
    public static final p70 a = new Object();
    public static final lf4 b = lf4.c("eventTimeMs");
    public static final lf4 c = lf4.c("eventCode");
    public static final lf4 d = lf4.c("complianceData");
    public static final lf4 e = lf4.c("eventUptimeMs");
    public static final lf4 f = lf4.c("sourceExtension");
    public static final lf4 g = lf4.c("sourceExtensionJsonProto3");
    public static final lf4 h = lf4.c("timezoneOffsetSeconds");
    public static final lf4 i = lf4.c("networkConnectionInfo");
    public static final lf4 j = lf4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        sl6 sl6Var = (sl6) obj;
        t08 t08Var = (t08) obj2;
        t08Var.g(b, ((ec0) sl6Var).a);
        ec0 ec0Var = (ec0) sl6Var;
        t08Var.a(c, ec0Var.b);
        t08Var.a(d, ec0Var.c);
        t08Var.g(e, ec0Var.d);
        t08Var.a(f, ec0Var.e);
        t08Var.a(g, ec0Var.f);
        t08Var.g(h, ec0Var.g);
        t08Var.a(i, ec0Var.h);
        t08Var.a(j, ec0Var.i);
    }
}
