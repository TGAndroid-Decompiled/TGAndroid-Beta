package defpackage;
public final class kyb extends tz9 implements Runnable {
    public final long f;

    public kyb(long j, xy2 xy2Var) {
        super(xy2Var, xy2Var.getContext());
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
