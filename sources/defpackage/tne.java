package defpackage;
public final class tne extends n2a implements Runnable {
    public final long f;

    public tne(long j, uy2 uy2Var) {
        super(uy2Var, uy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        xgh.b(this.d);
        i(new sne("Timed out waiting for " + this.f + " ms", this));
    }
}
