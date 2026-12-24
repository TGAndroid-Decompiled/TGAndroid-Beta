package defpackage;
public final class u80 implements m08 {
    public static final u80 a = new Object();
    public static final pe4 b = new pe4("currentCacheSizeBytes", o40.o(o40.n(p79.class, new ty(1))));
    public static final pe4 c = new pe4("maxCacheSizeBytes", o40.o(o40.n(p79.class, new ty(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        ygb ygbVar = (ygb) obj;
        n08 n08Var = (n08) obj2;
        n08Var.g(b, ygbVar.a);
        n08Var.g(c, ygbVar.b);
    }
}
