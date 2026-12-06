package defpackage;
public final class l8e implements nx7 {
    public static final l8e a = new Object();
    public static final yd4 b = new yd4("logEventKey", f10.n(pvb.q(oxd.class, new gwd(1))));
    public static final yd4 c = new yd4("eventCount", f10.n(pvb.q(oxd.class, new gwd(2))));
    public static final yd4 d = new yd4("inferenceDurationStats", f10.n(pvb.q(oxd.class, new gwd(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        r2e r2eVar = (r2e) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, r2eVar.a);
        ox7Var.a(c, r2eVar.b);
        ox7Var.a(d, r2eVar.c);
    }
}
