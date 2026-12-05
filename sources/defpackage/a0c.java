package defpackage;
public final class a0c extends a1a implements Runnable {
    public final long f;

    public a0c(long j, wy2 wy2Var) {
        super(wy2Var, wy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        oqe.b(this.d);
        i(new zzb("Timed out waiting for " + this.f + " ms", this));
    }
}
