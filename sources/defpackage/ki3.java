package defpackage;
public final class ki3 extends oc4 {
    public static final ki3 d;
    public p23 c;

    static {
        int i = c3c.c;
        int i2 = c3c.d;
        long j = c3c.e;
        String str = c3c.a;
        ?? l23Var = new l23();
        l23Var.c = new p23(i, j, str, i2);
        d = l23Var;
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final void d(i23 i23Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
