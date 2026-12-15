package defpackage;
public final class mf3 extends m84 {
    public static final mf3 d;
    public k03 c;

    static {
        int i = aub.c;
        int i2 = aub.d;
        long j = aub.e;
        String str = aub.a;
        ?? g03Var = new g03();
        g03Var.c = new k03(i, j, str, i2);
        d = g03Var;
    }

    @Override
    public final void c(d03 d03Var, Runnable runnable) {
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
