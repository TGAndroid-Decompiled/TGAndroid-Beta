package defpackage;
public final class iv5 extends ex5 {
    public static final long f = fy.a.objectFieldOffset(iv5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final ws4 e;

    public iv5(ws4 ws4Var) {
        this.e = ws4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (fy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
