package defpackage;
public final class pe3 extends p74 {
    public static final pe3 d;
    public qz2 c;

    static {
        int i = jrb.c;
        int i2 = jrb.d;
        long j = jrb.e;
        String str = jrb.a;
        ?? mz2Var = new mz2();
        mz2Var.c = new qz2(i, j, str, i2);
        d = mz2Var;
    }

    @Override
    public final void c(jz2 jz2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
