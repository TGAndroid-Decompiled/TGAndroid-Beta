package defpackage;
public final class dv5 implements c16 {
    public static final dv5 a = new Object();
    public static final ur8 b = new ur8("kotlin.Int", tr8.d);

    @Override
    public final void b(z30 z30Var, Object obj) {
        z30Var.d(((Number) obj).intValue());
    }

    @Override
    public final Object c(prf prfVar) {
        return Integer.valueOf(prfVar.c());
    }

    @Override
    public final aea d() {
        return b;
    }
}
