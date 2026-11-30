package defpackage;
public final class kw5 extends xa1 {
    public final tw5 r;

    public kw5(ix2 ix2Var, tw5 tw5Var) {
        super(1, ix2Var);
        this.r = tw5Var;
    }

    @Override
    public final Throwable p(tw5 tw5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof mw5) && (c = ((mw5) v).c()) != null) {
            return c;
        }
        if (v instanceof hq2) {
            return ((hq2) v).a;
        }
        return tw5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
