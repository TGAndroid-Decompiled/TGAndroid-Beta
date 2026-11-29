package defpackage;
public final class n60 implements et7 {
    public static final n60 a = new Object();
    public static final vb4 b = vb4.c("eventTimeMs");
    public static final vb4 c = vb4.c("eventCode");
    public static final vb4 d = vb4.c("complianceData");
    public static final vb4 e = vb4.c("eventUptimeMs");
    public static final vb4 f = vb4.c("sourceExtension");
    public static final vb4 g = vb4.c("sourceExtensionJsonProto3");
    public static final vb4 h = vb4.c("timezoneOffsetSeconds");
    public static final vb4 i = vb4.c("networkConnectionInfo");
    public static final vb4 j = vb4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        ag6 ag6Var = (ag6) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.g(b, ((cb0) ag6Var).a);
        cb0 cb0Var = (cb0) ag6Var;
        ft7Var.a(c, cb0Var.b);
        ft7Var.a(d, cb0Var.c);
        ft7Var.g(e, cb0Var.d);
        ft7Var.a(f, cb0Var.e);
        ft7Var.a(g, cb0Var.f);
        ft7Var.g(h, cb0Var.g);
        ft7Var.a(i, cb0Var.h);
        ft7Var.a(j, cb0Var.i);
    }
}
