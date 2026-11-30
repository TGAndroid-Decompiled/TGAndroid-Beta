package defpackage;
public final class nu5 extends jw5 {
    public static final long f = ex.a.objectFieldOffset(nu5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final rs4 e;

    public nu5(rs4 rs4Var) {
        this.e = rs4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (ex.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
