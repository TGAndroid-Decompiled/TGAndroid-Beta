package defpackage;
public final class ibc extends zaa implements Runnable {
    public final long f;

    public ibc(long j, v03 v03Var) {
        super(v03Var, v03Var.getContext());
        this.f = j;
    }

    @Override
    public final String D() {
        return super.D() + "(timeMillis=" + this.f + ')';
    }

    @Override
    public final void run() {
        g4f.b(this.d);
        i(new hbc("Timed out waiting for " + this.f + " ms", this));
    }
}
