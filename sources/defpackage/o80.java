package defpackage;
public final class o80 implements m08 {
    public static final o80 a = new Object();
    public static final pe4 b = new pe4("eventsDroppedCount", o40.o(o40.n(p79.class, new ty(1))));
    public static final pe4 c = new pe4("reason", o40.o(o40.n(p79.class, new ty(3))));

    @Override
    public final void a(Object obj, Object obj2) {
        ll6 ll6Var = (ll6) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, ll6Var.a);
        n08Var.a(c, ll6Var.b);
    }
}
