package defpackage;
public final class ix5 extends ez5 {
    public static final long f = qx.a.objectFieldOffset(ix5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final lu4 e;

    public ix5(lu4 lu4Var) {
        this.e = lu4Var;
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
