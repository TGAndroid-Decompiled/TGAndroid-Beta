package defpackage;
public final class sxb extends dz9 implements Runnable {
    public final long f;

    public sxb(long j, dy2 dy2Var) {
        super(dy2Var, dy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        aoe.b(this.d);
        i(new rxb("Timed out waiting for " + this.f + " ms", this));
    }
}
