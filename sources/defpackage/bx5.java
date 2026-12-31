package defpackage;
public final class bx5 extends bz5 {
    public static final long f = jy.a.objectFieldOffset(bx5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final hu4 e;

    public bx5(hu4 hu4Var) {
        this.e = hu4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (jy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
