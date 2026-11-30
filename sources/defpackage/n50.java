package defpackage;
public final class n50 implements cu7 {
    public static final n50 a = new Object();
    public static final ub4 b = ub4.c("eventTimeMs");
    public static final ub4 c = ub4.c("eventCode");
    public static final ub4 d = ub4.c("complianceData");
    public static final ub4 e = ub4.c("eventUptimeMs");
    public static final ub4 f = ub4.c("sourceExtension");
    public static final ub4 g = ub4.c("sourceExtensionJsonProto3");
    public static final ub4 h = ub4.c("timezoneOffsetSeconds");
    public static final ub4 i = ub4.c("networkConnectionInfo");
    public static final ub4 j = ub4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        kg6 kg6Var = (kg6) obj;
        du7 du7Var = (du7) obj2;
        du7Var.g(b, ((ca0) kg6Var).a);
        ca0 ca0Var = (ca0) kg6Var;
        du7Var.a(c, ca0Var.b);
        du7Var.a(d, ca0Var.c);
        du7Var.g(e, ca0Var.d);
        du7Var.a(f, ca0Var.e);
        du7Var.a(g, ca0Var.f);
        du7Var.g(h, ca0Var.g);
        du7Var.a(i, ca0Var.h);
        du7Var.a(j, ca0Var.i);
    }
}
