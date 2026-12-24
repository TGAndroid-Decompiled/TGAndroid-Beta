package defpackage;
public final class jp6 implements h46 {
    public static final jp6 a = new Object();
    public static final ex8 b = new ex8("kotlin.Long", dx8.e);

    @Override
    public final void b(k40 k40Var, Object obj) {
        k40Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(kzf kzfVar) {
        return Long.valueOf(kzfVar.g());
    }

    @Override
    public final nja d() {
        return b;
    }
}
