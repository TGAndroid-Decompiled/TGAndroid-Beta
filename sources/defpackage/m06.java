package defpackage;
public final class m06 extends j26 {
    public static final long f = cy.a.objectFieldOffset(m06.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final aw4 e;

    public m06(aw4 aw4Var) {
        this.e = aw4Var;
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
