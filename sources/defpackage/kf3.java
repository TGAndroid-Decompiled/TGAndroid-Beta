package defpackage;
public final class kf3 extends v84 {
    public static final kf3 d;
    public qz2 c;

    static {
        int i = xhe.c;
        int i2 = xhe.d;
        long j = xhe.e;
        String str = xhe.a;
        ?? mz2Var = new mz2();
        mz2Var.c = new qz2(i, j, str, i2);
        d = mz2Var;
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final void d(jz2 jz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
