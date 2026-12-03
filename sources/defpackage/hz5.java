package defpackage;
public final class hz5 extends wb1 {
    public final qz5 r;

    public hz5(xy2 xy2Var, qz5 qz5Var) {
        super(1, xy2Var);
        this.r = qz5Var;
    }

    @Override
    public final Throwable p(qz5 qz5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof jz5) && (c = ((jz5) v).c()) != null) {
            return c;
        }
        if (v instanceof pr2) {
            return ((pr2) v).a;
        }
        return qz5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
