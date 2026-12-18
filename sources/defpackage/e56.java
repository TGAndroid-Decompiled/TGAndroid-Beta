package defpackage;
public final class e56 extends d76 {
    public static final long f = ey.a.objectFieldOffset(e56.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final xz4 e;

    public e56(xz4 xz4Var) {
        this.e = xz4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (ey.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
