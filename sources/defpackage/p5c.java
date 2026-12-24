package defpackage;
public final class p5c extends d5a implements Runnable {
    public final long f;

    public p5c(long j, nz2 nz2Var) {
        super(nz2Var, nz2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        pwe.b(this.d);
        i(new o5c("Timed out waiting for " + this.f + " ms", this));
    }
}
