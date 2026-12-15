package defpackage;
public final class u80 implements iz7 {
    public static final u80 a = new Object();
    public static final se4 b = new se4("currentCacheSizeBytes", o40.o(o40.n(v59.class, new ty(1))));
    public static final se4 c = new se4("maxCacheSizeBytes", o40.o(o40.n(v59.class, new ty(2))));

    @Override
    public final void a(Object obj, Object obj2) {
        efb efbVar = (efb) obj;
        jz7 jz7Var = (jz7) obj2;
        jz7Var.g(b, efbVar.a);
        jz7Var.g(c, efbVar.b);
    }
}
