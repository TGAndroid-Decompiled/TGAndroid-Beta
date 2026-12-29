package defpackage;
public final class n06 extends m26 {
    public static final long f = ny.a.objectFieldOffset(n06.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final xw4 e;

    public n06(xw4 xw4Var) {
        this.e = xw4Var;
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
