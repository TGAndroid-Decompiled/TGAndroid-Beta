package defpackage;
public final class az5 extends x06 {
    public static final long f = ay.a.objectFieldOffset(az5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final dv4 e;

    public az5(dv4 dv4Var) {
        this.e = dv4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (ay.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
