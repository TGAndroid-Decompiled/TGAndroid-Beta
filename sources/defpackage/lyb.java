package defpackage;
public final class lyb extends tz9 implements Runnable {
    public final long f;

    public lyb(long j, wy2 wy2Var) {
        super(wy2Var, wy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        zoe.b(this.d);
        i(new kyb("Timed out waiting for " + this.f + " ms", this));
    }
}
