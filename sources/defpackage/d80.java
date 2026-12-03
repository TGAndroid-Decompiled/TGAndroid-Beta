package defpackage;
public final class d80 implements xv7 {
    public static final d80 a = new Object();
    public static final ld4 b = new ld4("eventsDroppedCount", a10.n(a10.m(x19.class, new jy(1))));
    public static final ld4 c = new ld4("reason", a10.n(a10.m(x19.class, new jy(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        fi6 fi6Var = (fi6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, fi6Var.a);
        yv7Var.a(c, fi6Var.b);
    }
}
