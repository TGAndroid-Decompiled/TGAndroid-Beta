package defpackage;
public final class k60 implements wv7 {
    public static final k60 a = new Object();
    public static final kd4 b = kd4.c("eventTimeMs");
    public static final kd4 c = kd4.c("eventCode");
    public static final kd4 d = kd4.c("complianceData");
    public static final kd4 e = kd4.c("eventUptimeMs");
    public static final kd4 f = kd4.c("sourceExtension");
    public static final kd4 g = kd4.c("sourceExtensionJsonProto3");
    public static final kd4 h = kd4.c("timezoneOffsetSeconds");
    public static final kd4 i = kd4.c("networkConnectionInfo");
    public static final kd4 j = kd4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        bi6 bi6Var = (bi6) obj;
        xv7 xv7Var = (xv7) obj2;
        xv7Var.g(b, ((za0) bi6Var).a);
        za0 za0Var = (za0) bi6Var;
        xv7Var.a(c, za0Var.b);
        xv7Var.a(d, za0Var.c);
        xv7Var.g(e, za0Var.d);
        xv7Var.a(f, za0Var.e);
        xv7Var.a(g, za0Var.f);
        xv7Var.g(h, za0Var.g);
        xv7Var.a(i, za0Var.h);
        xv7Var.a(j, za0Var.i);
    }
}
