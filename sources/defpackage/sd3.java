package defpackage;
public final class sd3 extends u64 {
    public static final sd3 d;
    public by2 c;

    static {
        int i = zqe.c;
        int i2 = zqe.d;
        long j = zqe.e;
        String str = zqe.a;
        ?? xx2Var = new xx2();
        xx2Var.c = new by2(i, j, str, i2);
        d = xx2Var;
    }

    @Override
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override
    public final void d(ux2 ux2Var, Runnable runnable) {
        this.c.b(runnable, false);
    }

    @Override
    public final String toString() {
        return "Dispatchers.Default";
    }
}
