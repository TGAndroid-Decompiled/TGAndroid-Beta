package defpackage;
public final class cd3 extends z54 {
    public static final cd3 d;
    public ey2 c;

    static {
        int i = wnb.c;
        int i2 = wnb.d;
        long j = wnb.e;
        String str = wnb.a;
        ?? ay2Var = new ay2();
        ay2Var.c = new ey2(i, j, str, i2);
        d = ay2Var;
    }

    @Override
    public final void c(xx2 xx2Var, Runnable runnable) {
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
