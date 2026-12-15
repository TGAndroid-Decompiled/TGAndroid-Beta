package defpackage;
public final class u80 implements cz7 {
    public static final u80 a = new Object();
    public static final pe4 b = new pe4("currentCacheSizeBytes", o40.o(o40.n(p59.class, new ty(1))));
    public static final pe4 c = new pe4("maxCacheSizeBytes", o40.o(o40.n(p59.class, new ty(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        xeb xebVar = (xeb) obj;
        dz7 dz7Var = (dz7) obj2;
        dz7Var.g(b, xebVar.a);
        dz7Var.g(c, xebVar.b);
    }
}
