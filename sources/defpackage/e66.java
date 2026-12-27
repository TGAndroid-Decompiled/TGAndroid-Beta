package defpackage;
public final class e66 extends d86 {
    public static final long f = cz.a.objectFieldOffset(e66.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final w05 e;

    public e66(w05 w05Var) {
        this.e = w05Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (cz.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
