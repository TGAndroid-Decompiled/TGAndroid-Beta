package defpackage;
public final class l60 implements gx7 {
    public static final l60 a = new Object();
    public static final ud4 b = ud4.c("eventTimeMs");
    public static final ud4 c = ud4.c("eventCode");
    public static final ud4 d = ud4.c("complianceData");
    public static final ud4 e = ud4.c("eventUptimeMs");
    public static final ud4 f = ud4.c("sourceExtension");
    public static final ud4 g = ud4.c("sourceExtensionJsonProto3");
    public static final ud4 h = ud4.c("timezoneOffsetSeconds");
    public static final ud4 i = ud4.c("networkConnectionInfo");
    public static final ud4 j = ud4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        ni6 ni6Var = (ni6) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.g(b, ((ab0) ni6Var).a);
        ab0 ab0Var = (ab0) ni6Var;
        hx7Var.a(c, ab0Var.b);
        hx7Var.a(d, ab0Var.c);
        hx7Var.g(e, ab0Var.d);
        hx7Var.a(f, ab0Var.e);
        hx7Var.a(g, ab0Var.f);
        hx7Var.g(h, ab0Var.g);
        hx7Var.a(i, ab0Var.h);
        hx7Var.a(j, ab0Var.i);
    }
}
