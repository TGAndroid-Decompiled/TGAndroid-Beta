package defpackage;
public final class v60 implements fy7 {
    public static final v60 a = new Object();
    public static final be4 b = be4.c("eventTimeMs");
    public static final be4 c = be4.c("eventCode");
    public static final be4 d = be4.c("complianceData");
    public static final be4 e = be4.c("eventUptimeMs");
    public static final be4 f = be4.c("sourceExtension");
    public static final be4 g = be4.c("sourceExtensionJsonProto3");
    public static final be4 h = be4.c("timezoneOffsetSeconds");
    public static final be4 i = be4.c("networkConnectionInfo");
    public static final be4 j = be4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        wj6 wj6Var = (wj6) obj;
        gy7 gy7Var = (gy7) obj2;
        gy7Var.g(b, ((kb0) wj6Var).a);
        kb0 kb0Var = (kb0) wj6Var;
        gy7Var.a(c, kb0Var.b);
        gy7Var.a(d, kb0Var.c);
        gy7Var.g(e, kb0Var.d);
        gy7Var.a(f, kb0Var.e);
        gy7Var.a(g, kb0Var.f);
        gy7Var.g(h, kb0Var.g);
        gy7Var.a(i, kb0Var.h);
        gy7Var.a(j, kb0Var.i);
    }
}
