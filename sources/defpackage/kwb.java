package defpackage;
public final class kwb extends ay9 implements Runnable {
    public final long f;

    public kwb(long j, kx2 kx2Var) {
        super(kx2Var, kx2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        tme.b(this.d);
        i(new jwb("Timed out waiting for " + this.f + " ms", this));
    }
}
