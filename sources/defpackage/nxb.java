package defpackage;
public final class nxb extends zy9 implements Runnable {
    public final long f;

    public nxb(long j, dy2 dy2Var) {
        super(dy2Var, dy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        wne.b(this.d);
        i(new mxb("Timed out waiting for " + this.f + " ms", this));
    }
}
