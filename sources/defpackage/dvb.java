package defpackage;
public final class dvb extends sw9 implements Runnable {
    public final long f;

    public dvb(long j, ix2 ix2Var) {
        super(ix2Var, ix2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        xke.b(this.d);
        i(new cvb("Timed out waiting for " + this.f + " ms", this));
    }
}
