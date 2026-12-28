package defpackage;
public final class m06 extends l26 {
    public static final long f = ny.a.objectFieldOffset(m06.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final ww4 e;

    public m06(ww4 ww4Var) {
        this.e = ww4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (ny.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
