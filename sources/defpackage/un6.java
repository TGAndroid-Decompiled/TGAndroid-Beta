package defpackage;
public final class un6 implements v26 {
    public static final un6 a = new Object();
    public static final iu8 b = new iu8("kotlin.Long", hu8.e);

    @Override
    public final void b(k40 k40Var, Object obj) {
        k40Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(vtf vtfVar) {
        return Long.valueOf(vtfVar.f());
    }

    @Override
    public final gga d() {
        return b;
    }
}
