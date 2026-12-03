package defpackage;
public final class qe3 extends q74 {
    public static final qe3 d;
    public rz2 c;

    static {
        int i = wpb.c;
        int i2 = wpb.d;
        long j = wpb.e;
        String str = wpb.a;
        ?? nz2Var = new nz2();
        nz2Var.c = new rz2(i, j, str, i2);
        d = nz2Var;
    }

    @Override
    public final void c(kz2 kz2Var, Runnable runnable) {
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
