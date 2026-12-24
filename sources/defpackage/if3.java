package defpackage;
public final class if3 extends k84 {
    public static final if3 d;
    public h03 c;

    static {
        int i = nwb.c;
        int i2 = nwb.d;
        long j = nwb.e;
        String str = nwb.a;
        ?? d03Var = new d03();
        d03Var.c = new h03(i, j, str, i2);
        d = d03Var;
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final void d(a03 a03Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
