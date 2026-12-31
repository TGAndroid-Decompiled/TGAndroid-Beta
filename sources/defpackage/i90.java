package defpackage;
public final class i90 implements lw7 {
    public static final i90 a = new Object();
    public static final hd4 b = new hd4("currentCacheSizeBytes", c50.o(c50.n(p19.class, new dz(1))));
    public static final hd4 c = new hd4("maxCacheSizeBytes", c50.o(c50.n(p19.class, new dz(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        t7b t7bVar = (t7b) obj;
        mw7 mw7Var = (mw7) obj2;
        mw7Var.g(b, t7bVar.a);
        mw7Var.g(c, t7bVar.b);
    }
}
