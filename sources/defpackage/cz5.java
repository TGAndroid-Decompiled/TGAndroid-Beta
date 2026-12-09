package defpackage;
public final class cz5 extends z06 {
    public static final long f = cy.a.objectFieldOffset(cz5.class.getDeclaredField("_invoked$volatile"));
    private volatile int _invoked$volatile = 0;
    public final fv4 e;

    public cz5(fv4 fv4Var) {
        this.e = fv4Var;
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
