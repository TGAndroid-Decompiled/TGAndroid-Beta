package defpackage;
public final class n26 extends mc1 {
    public final w26 r;

    public n26(wy2 wy2Var, w26 w26Var) {
        super(1, wy2Var);
        this.r = w26Var;
    }

    @Override
    public final Throwable p(w26 w26Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof p26) && (c = ((p26) v).c()) != null) {
            return c;
        }
        if (v instanceof vr2) {
            return ((vr2) v).a;
        }
        return w26Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
