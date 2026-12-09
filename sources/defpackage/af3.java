package defpackage;
public final class af3 extends x74 {
    public static final af3 d;
    public a03 c;

    static {
        int i = lsb.c;
        int i2 = lsb.d;
        long j = lsb.e;
        String str = lsb.a;
        ?? wz2Var = new wz2();
        wz2Var.c = new a03(i, j, str, i2);
        d = wz2Var;
    }

    @Override
    public final void c(tz2 tz2Var, Runnable runnable) {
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
