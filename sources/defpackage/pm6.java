package defpackage;
public final class pm6 implements s16 {
    public static final pm6 a = new Object();
    public static final lt8 b = new lt8("kotlin.Long", kt8.e);

    @Override
    public final void b(f40 f40Var, Object obj) {
        f40Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(ktf ktfVar) {
        return Long.valueOf(ktfVar.f());
    }

    @Override
    public final tfa d() {
        return b;
    }
}
