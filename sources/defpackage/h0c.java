package defpackage;
public final class h0c extends l1a implements Runnable {
    public final long f;

    public h0c(long j, bz2 bz2Var) {
        super(bz2Var, bz2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        tqe.b(this.d);
        i(new g0c("Timed out waiting for " + this.f + " ms", this));
    }
}
