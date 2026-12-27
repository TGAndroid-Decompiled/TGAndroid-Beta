package defpackage;
public final class rwd extends fca implements Runnable {
    public final long f;

    public rwd(long j, p13 p13Var) {
        super(p13Var, p13Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        eqg.b(this.d);
        i(new qwd("Timed out waiting for " + this.f + " ms", this));
    }
}
