package defpackage;
public final class jx5 extends fz5 {
    public static final long f = qx.a.objectFieldOffset(jx5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final mu4 e;

    public jx5(mu4 mu4Var) {
        this.e = mu4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (qx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
