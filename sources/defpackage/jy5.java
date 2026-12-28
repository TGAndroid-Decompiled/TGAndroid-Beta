package defpackage;
public final class jy5 implements d46 {
    public static final jy5 a = new Object();
    public static final cv8 b = new cv8("kotlin.Int", bv8.d);

    @Override
    public final void b(d50 d50Var, Object obj) {
        d50Var.d(((Number) obj).intValue());
    }

    @Override
    public final Object c(iii iiiVar) {
        return Integer.valueOf(iiiVar.d());
    }

    @Override
    public final uga d() {
        return b;
    }
}
