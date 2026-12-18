package defpackage;
public final class ih3 extends kb4 {
    public static final ih3 d;
    public p13 c;

    static {
        int i = h2c.c;
        int i2 = h2c.d;
        long j = h2c.e;
        String str = h2c.a;
        ?? l13Var = new l13();
        l13Var.c = new p13(i, j, str, i2);
        d = l13Var;
    }

    @Override
    public final void c(i13 i13Var, Runnable runnable) {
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
