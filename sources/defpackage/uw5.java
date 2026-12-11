package defpackage;
public final class uw5 implements v26 {
    public static final uw5 a = new Object();
    public static final iu8 b = new iu8("kotlin.Int", hu8.d);

    @Override
    public final void b(k40 k40Var, Object obj) {
        k40Var.d(((Number) obj).intValue());
    }

    @Override
    public final Object c(vtf vtfVar) {
        return Integer.valueOf(vtfVar.d());
    }

    @Override
    public final gga d() {
        return b;
    }
}
