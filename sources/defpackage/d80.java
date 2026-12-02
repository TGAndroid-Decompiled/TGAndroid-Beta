package defpackage;
public final class d80 implements xv7 {
    public static final d80 a = new Object();
    public static final ld4 b = new ld4("logSource", z00.n(z00.m(x19.class, new iy(1))));
    public static final ld4 c = new ld4("logEventDropped", z00.n(z00.m(x19.class, new iy(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        gi6 gi6Var = (gi6) obj;
        yv7 yv7Var = (yv7) obj2;
        yv7Var.a(b, gi6Var.a);
        yv7Var.a(c, gi6Var.b);
    }
}
