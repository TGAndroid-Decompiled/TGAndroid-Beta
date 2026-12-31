package defpackage;
public final class k70 implements lw7 {
    public static final k70 a = new Object();
    public static final hd4 b = hd4.c("eventTimeMs");
    public static final hd4 c = hd4.c("eventCode");
    public static final hd4 d = hd4.c("complianceData");
    public static final hd4 e = hd4.c("eventUptimeMs");
    public static final hd4 f = hd4.c("sourceExtension");
    public static final hd4 g = hd4.c("sourceExtensionJsonProto3");
    public static final hd4 h = hd4.c("timezoneOffsetSeconds");
    public static final hd4 i = hd4.c("networkConnectionInfo");
    public static final hd4 j = hd4.c("experimentIds");

    @Override
    public final void a(Object obj, Object obj2) {
        bi6 bi6Var = (bi6) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.g(b, ((zb0) bi6Var).a);
        zb0 zb0Var = (zb0) bi6Var;
        mw7Var.a(c, zb0Var.b);
        mw7Var.a(d, zb0Var.c);
        mw7Var.g(e, zb0Var.d);
        mw7Var.a(f, zb0Var.e);
        mw7Var.a(g, zb0Var.f);
        mw7Var.g(h, zb0Var.g);
        mw7Var.a(i, zb0Var.h);
        mw7Var.a(j, zb0Var.i);
    }
}
