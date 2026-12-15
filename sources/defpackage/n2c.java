package defpackage;
public final class n2c extends d3a implements Runnable {
    public final long f;

    public n2c(long j, qz2 qz2Var) {
        super(qz2Var, qz2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        yse.b(this.d);
        i(new m2c("Timed out waiting for " + this.f + " ms", this));
    }
}
