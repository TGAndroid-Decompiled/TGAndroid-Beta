package defpackage;
public final class jf3 extends u84 {
    public static final jf3 d;
    public oz2 c;

    static {
        int i = bfe.c;
        int i2 = bfe.d;
        long j = bfe.e;
        String str = bfe.a;
        ?? kz2Var = new kz2();
        kz2Var.c = new oz2(i, j, str, i2);
        d = kz2Var;
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final void d(hz2 hz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
