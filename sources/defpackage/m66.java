package defpackage;
public final class m66 extends l86 {
    public static final long f = ez.a.objectFieldOffset(m66.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final c15 e;

    public m66(c15 c15Var) {
        this.e = c15Var;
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
