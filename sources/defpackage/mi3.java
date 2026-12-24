package defpackage;
public final class mi3 extends qc4 {
    public static final mi3 d;
    public r23 c;

    static {
        int i = i4c.c;
        int i2 = i4c.d;
        long j = i4c.e;
        String str = i4c.a;
        ?? n23Var = new n23();
        n23Var.c = new r23(i, j, str, i2);
        d = n23Var;
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final void d(k23 k23Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
