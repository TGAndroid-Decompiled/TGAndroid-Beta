package defpackage;
public final class dcc extends nba implements Runnable {
    public final long f;

    public dcc(long j, v13 v13Var) {
        super(v13Var, v13Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        p5f.b(this.d);
        i(new ccc("Timed out waiting for " + this.f + " ms", this));
    }
}
