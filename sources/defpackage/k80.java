package defpackage;
public final class k80 implements xv7 {
    public static final k80 a = new Object();
    public static final ld4 b = new ld4("startMs", a10.n(a10.m(x19.class, new jy(1))));
    public static final ld4 c = new ld4("endMs", a10.n(a10.m(x19.class, new jy(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        rxb rxbVar = (rxb) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.g(b, rxbVar.a);
        yv7Var.g(c, rxbVar.b);
    }
}
