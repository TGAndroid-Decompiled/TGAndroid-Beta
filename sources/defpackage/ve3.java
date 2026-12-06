package defpackage;
public final class ve3 extends t74 {
    public static final ve3 d;
    public vz2 c;

    static {
        int i = qrb.c;
        int i2 = qrb.d;
        long j = qrb.e;
        String str = qrb.a;
        ?? rz2Var = new rz2();
        rz2Var.c = new vz2(i, j, str, i2);
        d = rz2Var;
    }

    @Override
    public final void c(oz2 oz2Var, Runnable runnable) {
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
