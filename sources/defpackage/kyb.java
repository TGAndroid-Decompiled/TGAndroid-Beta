package defpackage;
public final class kyb extends sz9 implements Runnable {
    public final long f;

    public kyb(long j, wy2 wy2Var) {
        super(wy2Var, wy2Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        yoe.b(this.d);
        i(new jyb("Timed out waiting for " + this.f + " ms", this));
    }
}
