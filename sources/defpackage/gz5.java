package defpackage;
public final class gz5 extends vb1 {
    public final pz5 r;

    public gz5(wy2 wy2Var, pz5 pz5Var) {
        super(1, wy2Var);
        this.r = pz5Var;
    }

    @Override
    public final Throwable p(pz5 pz5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof iz5) && (c = ((iz5) v).c()) != null) {
            return c;
        }
        if (v instanceof or2) {
            return ((or2) v).a;
        }
        return pz5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
