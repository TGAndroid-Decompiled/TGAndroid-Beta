package defpackage;
public final class dj6 implements iy5 {
    public static final dj6 a = new Object();
    public static final to8 b = new to8("kotlin.Long", so8.e);

    @Override
    public final void b(c30 c30Var, Object obj) {
        c30Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(vnf vnfVar) {
        return Long.valueOf(vnfVar.g());
    }

    @Override
    public final bba d() {
        return b;
    }
}
