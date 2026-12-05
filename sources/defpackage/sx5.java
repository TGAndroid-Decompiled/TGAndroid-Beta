package defpackage;
public final class sx5 extends qz5 {
    public static final long f = rx.a.objectFieldOffset(sx5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final vu4 e;

    public sx5(vu4 vu4Var) {
        this.e = vu4Var;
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
