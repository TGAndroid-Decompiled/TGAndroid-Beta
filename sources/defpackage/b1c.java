package defpackage;
public final class b1c extends g2a implements Runnable {
    public final long f;

    public b1c(long j, gz2 gz2Var) {
        super(gz2Var, gz2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        mre.b(this.d);
        i(new a1c("Timed out waiting for " + this.f + " ms", this));
    }
}
