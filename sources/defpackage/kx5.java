package defpackage;
public final class kx5 extends gz5 {
    public static final long f = rx.a.objectFieldOffset(kx5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final nu4 e;

    public kx5(nu4 nu4Var) {
        this.e = nu4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (rx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
