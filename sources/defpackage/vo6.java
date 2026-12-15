package defpackage;
public final class vo6 implements w36 {
    public static final vo6 a = new Object();
    public static final ov8 b = new ov8("kotlin.Long", nv8.e);

    @Override
    public final void b(k40 k40Var, Object obj) {
        k40Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(cwf cwfVar) {
        return Long.valueOf(cwfVar.g());
    }

    @Override
    public final rha d() {
        return b;
    }
}
