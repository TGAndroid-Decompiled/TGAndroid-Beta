package defpackage;
public final class o80 implements nx7 {
    public static final o80 a = new Object();
    public static final yd4 b = new yd4("currentCacheSizeBytes", f10.n(f10.m(n39.class, new oy(1))));
    public static final yd4 c = new yd4("maxCacheSizeBytes", f10.n(f10.m(n39.class, new oy(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        vcb vcbVar = (vcb) obj;
        ox7 ox7Var = (ox7) obj2;
        ox7Var.g(b, vcbVar.a);
        ox7Var.g(c, vcbVar.b);
    }
}
