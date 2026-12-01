package defpackage;
public final class o5e implements dv7 {
    public static final o5e a = new Object();
    public static final pc4 b = new pc4("logEventKey", m00.n(ksb.r(rud.class, new jtd(1))));
    public static final pc4 c = new pc4("eventCount", m00.n(ksb.r(rud.class, new jtd(2))));
    public static final pc4 d = new pc4("inferenceDurationStats", m00.n(ksb.r(rud.class, new jtd(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        tzd tzdVar = (tzd) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, tzdVar.a);
        ev7Var.a(c, tzdVar.b);
        ev7Var.a(d, tzdVar.c);
    }
}
