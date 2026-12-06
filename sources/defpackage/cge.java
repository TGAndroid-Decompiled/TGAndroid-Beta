package defpackage;
public final class cge implements nx7 {
    public static final cge a = new Object();
    public static final yd4 b = new yd4("logEventKey", f10.n(pvb.p(kvd.class, new ftd(1))));
    public static final yd4 c = new yd4("eventCount", f10.n(pvb.p(kvd.class, new ftd(2))));
    public static final yd4 d = new yd4("inferenceDurationStats", f10.n(pvb.p(kvd.class, new ftd(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        v5e v5eVar = (v5e) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.a(b, v5eVar.a);
        ox7Var.a(c, v5eVar.b);
        ox7Var.a(d, v5eVar.c);
    }
}
