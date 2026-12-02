package defpackage;
public final class c80 implements xv7 {
    public static final c80 a = new Object();
    public static final ld4 b = new ld4("eventsDroppedCount", z00.n(z00.m(x19.class, new iy(1))));
    public static final ld4 c = new ld4("reason", z00.n(z00.m(x19.class, new iy(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        ei6 ei6Var = (ei6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, ei6Var.a);
        yv7Var.a(c, ei6Var.b);
    }
}
