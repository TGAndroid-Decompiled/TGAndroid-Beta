package defpackage;
public final class qv5 extends mx5 {
    public static final long f = ex.a.objectFieldOffset(qv5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final ws4 e;

    public qv5(ws4 ws4Var) {
        this.e = ws4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (ex.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
