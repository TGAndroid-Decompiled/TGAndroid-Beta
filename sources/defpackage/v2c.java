package defpackage;
public final class v2c extends g3a implements Runnable {
    public final long f;

    public v2c(long j, qz2 qz2Var) {
        super(qz2Var, qz2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        ite.b(this.d);
        i(new u2c("Timed out waiting for " + this.f + " ms", this));
    }
}
