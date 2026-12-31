package defpackage;
public final class rze extends ky9 implements Runnable {
    public final long f;

    public rze(long j, hx2 hx2Var) {
        super(hx2Var, hx2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        cth.b(this.d);
        i(new qze("Timed out waiting for " + this.f + " ms", this));
    }
}
