package defpackage;
public final class pvb extends cx9 implements Runnable {
    public final long f;

    public pvb(long j, fy2 fy2Var) {
        super(fy2Var, fy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        mle.b(this.d);
        i(new ovb("Timed out waiting for " + this.f + " ms", this));
    }
}
