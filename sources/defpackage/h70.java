package defpackage;
public final class h70 implements j58 {
    public static final h70 a = new Object();
    public static final fi4 b = fi4.c("eventTimeMs");
    public static final fi4 c = fi4.c("eventCode");
    public static final fi4 d = fi4.c("complianceData");
    public static final fi4 e = fi4.c("eventUptimeMs");
    public static final fi4 f = fi4.c("sourceExtension");
    public static final fi4 g = fi4.c("sourceExtensionJsonProto3");
    public static final fi4 h = fi4.c("timezoneOffsetSeconds");
    public static final fi4 i = fi4.c("networkConnectionInfo");
    public static final fi4 j = fi4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        cq6 cq6Var = (cq6) obj;
        k58 k58Var = (k58) obj2;
        k58Var.g(b, ((wb0) cq6Var).a);
        wb0 wb0Var = (wb0) cq6Var;
        k58Var.a(c, wb0Var.b);
        k58Var.a(d, wb0Var.c);
        k58Var.g(e, wb0Var.d);
        k58Var.a(f, wb0Var.e);
        k58Var.a(g, wb0Var.f);
        k58Var.g(h, wb0Var.g);
        k58Var.a(i, wb0Var.h);
        k58Var.a(j, wb0Var.i);
    }
}
