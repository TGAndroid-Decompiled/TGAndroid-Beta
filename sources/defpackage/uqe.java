package defpackage;
public final class uqe extends i4a implements Runnable {
    public final long f;

    public uqe(long j, wy2 wy2Var) {
        super(wy2Var, wy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        qkh.b(this.d);
        i(new tqe("Timed out waiting for " + this.f + " ms", this));
    }
}
