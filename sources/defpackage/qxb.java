package defpackage;
public final class qxb extends cz9 implements Runnable {
    public final long f;

    public qxb(long j, dy2 dy2Var) {
        super(dy2Var, dy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        zne.b(this.d);
        i(new pxb("Timed out waiting for " + this.f + " ms", this));
    }
}
