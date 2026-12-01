package defpackage;
public final class pw5 extends ly5 {
    public static final long f = dx.a.objectFieldOffset(pw5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final tt4 e;

    public pw5(tt4 tt4Var) {
        this.e = tt4Var;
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
