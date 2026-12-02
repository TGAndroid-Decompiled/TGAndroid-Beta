package defpackage;
public final class r6e implements xv7 {
    public static final r6e a = new Object();
    public static final ld4 b = new ld4("logEventKey", z00.n(utb.q(uvd.class, new mud(1))));
    public static final ld4 c = new ld4("eventCount", z00.n(utb.q(uvd.class, new mud(2))));
    public static final ld4 d = new ld4("inferenceDurationStats", z00.n(utb.q(uvd.class, new mud(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        x0e x0eVar = (x0e) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, x0eVar.a);
        yv7Var.a(c, x0eVar.b);
        yv7Var.a(d, x0eVar.c);
    }
}
