package defpackage;
public final class di3 extends jc4 {
    public static final di3 d;
    public j23 c;

    static {
        int i = nnd.c;
        int i2 = nnd.d;
        long j = nnd.e;
        String str = nnd.a;
        ?? f23Var = new f23();
        f23Var.c = new j23(i, j, str, i2);
        d = f23Var;
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final void d(c23 c23Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
