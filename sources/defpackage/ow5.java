package defpackage;
public final class ow5 extends ky5 {
    public static final long f = dx.a.objectFieldOffset(ow5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final st4 e;

    public ow5(st4 st4Var) {
        this.e = st4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (dx.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
