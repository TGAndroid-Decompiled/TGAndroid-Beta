package defpackage;
public final class qo6 implements r36 {
    public static final qo6 a = new Object();
    public static final iv8 b = new iv8("kotlin.Long", hv8.e);

    @Override
    public final void b(k40 k40Var, Object obj) {
        k40Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(ovf ovfVar) {
        return Long.valueOf(ovfVar.g());
    }

    @Override
    public final lha d() {
        return b;
    }
}
