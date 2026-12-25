package defpackage;
public final class j66 extends i86 {
    public static final long f = ez.a.objectFieldOffset(j66.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final a15 e;

    public j66(a15 a15Var) {
        this.e = a15Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (ez.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
