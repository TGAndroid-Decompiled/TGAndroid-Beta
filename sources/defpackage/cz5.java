package defpackage;
public final class cz5 extends xb1 {
    public final lz5 r;

    public cz5(hx2 hx2Var, lz5 lz5Var) {
        super(1, hx2Var);
        this.r = lz5Var;
    }

    @Override
    public final Throwable p(lz5 lz5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof ez5) && (c = ((ez5) v).c()) != null) {
            return c;
        }
        if (v instanceof fq2) {
            return ((fq2) v).a;
        }
        return lz5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
