package defpackage;
public final class u80 implements fz7 {
    public static final u80 a = new Object();
    public static final re4 b = new re4("currentCacheSizeBytes", o40.o(o40.n(s59.class, new ty(1))));
    public static final re4 c = new re4("maxCacheSizeBytes", o40.o(o40.n(s59.class, new ty(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        bfb bfbVar = (bfb) obj;
        gz7 gz7Var = (gz7) obj2;
        gz7Var.g(b, bfbVar.a);
        gz7Var.g(c, bfbVar.b);
    }
}
