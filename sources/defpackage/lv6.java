package defpackage;
public final class lv6 implements ia6 {
    public static final lv6 a = new Object();
    public static final u39 b = new u39("kotlin.Long", t39.e);

    @Override
    public final void b(u50 u50Var, Object obj) {
        u50Var.e(((Number) obj).longValue());
    }

    @Override
    public final Object c(u8g u8gVar) {
        return Long.valueOf(u8gVar.g());
    }

    @Override
    public final fra d() {
        return b;
    }
}
