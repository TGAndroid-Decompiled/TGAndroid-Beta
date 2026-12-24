package defpackage;
public final class m80 implements m08 {
    public static final m80 a = new Object();
    public static final pe4 b = new pe4("window", o40.o(o40.n(p79.class, new ty(1))));
    public static final pe4 c = new pe4("logSourceMetrics", o40.o(o40.n(p79.class, new ty(2))));
    public static final pe4 d = new pe4("globalMetrics", o40.o(o40.n(p79.class, new ty(3))));
    public static final pe4 e = new pe4("appNamespace", o40.o(o40.n(p79.class, new ty(4))));

    @Override
    public final void a(Object obj, Object obj2) {
        sl2 sl2Var = (sl2) obj;
        n08 n08Var = (n08) obj2;
        n08Var.a(b, sl2Var.a);
        n08Var.a(c, sl2Var.b);
        n08Var.a(d, sl2Var.c);
        n08Var.a(e, sl2Var.d);
    }
}
