package defpackage;
public final class fz5 extends vb1 {
    public final oz5 r;

    public fz5(wy2 wy2Var, oz5 oz5Var) {
        super(1, wy2Var);
        this.r = oz5Var;
    }

    @Override
    public final Throwable p(oz5 oz5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof hz5) && (c = ((hz5) v).c()) != null) {
            return c;
        }
        if (v instanceof or2) {
            return ((or2) v).a;
        }
        return oz5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
