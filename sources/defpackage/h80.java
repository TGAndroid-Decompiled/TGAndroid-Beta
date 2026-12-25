package defpackage;
public final class h80 implements k68 {
    public static final h80 a = new Object();
    public static final hj4 b = hj4.c("eventTimeMs");
    public static final hj4 c = hj4.c("eventCode");
    public static final hj4 d = hj4.c("complianceData");
    public static final hj4 e = hj4.c("eventUptimeMs");
    public static final hj4 f = hj4.c("sourceExtension");
    public static final hj4 g = hj4.c("sourceExtensionJsonProto3");
    public static final hj4 h = hj4.c("timezoneOffsetSeconds");
    public static final hj4 i = hj4.c("networkConnectionInfo");
    public static final hj4 j = hj4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        ir6 ir6Var = (ir6) obj;
        l68 l68Var = (l68) obj2;
        l68Var.g(b, ((wc0) ir6Var).a);
        wc0 wc0Var = (wc0) ir6Var;
        l68Var.a(c, wc0Var.b);
        l68Var.a(d, wc0Var.c);
        l68Var.g(e, wc0Var.d);
        l68Var.a(f, wc0Var.e);
        l68Var.a(g, wc0Var.f);
        l68Var.g(h, wc0Var.g);
        l68Var.a(i, wc0Var.h);
        l68Var.a(j, wc0Var.i);
    }
}
