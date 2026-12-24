package defpackage;
public final class ndc extends nca implements Runnable {
    public final long f;

    public ndc(long j, x13 x13Var) {
        super(x13Var, x13Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        t6f.b(this.d);
        i(new mdc("Timed out waiting for " + this.f + " ms", this));
    }
}
