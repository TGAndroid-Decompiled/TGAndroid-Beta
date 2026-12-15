package defpackage;
public final class b06 extends y16 {
    public static final long f = cy.a.objectFieldOffset(b06.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final vv4 e;

    public b06(vv4 vv4Var) {
        this.e = vv4Var;
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final void l(Throwable th) {
        if (cy.a.compareAndSwapInt(this, f, 0, 1)) {
            this.e.invoke(th);
        }
    }
}
