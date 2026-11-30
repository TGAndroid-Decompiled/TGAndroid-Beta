package defpackage;
public final class nx5 extends xa1 {
    public final wx5 r;

    public nx5(kx2 kx2Var, wx5 wx5Var) {
        super(1, kx2Var);
        this.r = wx5Var;
    }

    @Override
    public final Throwable p(wx5 wx5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof px5) && (c = ((px5) v).c()) != null) {
            return c;
        }
        if (v instanceof iq2) {
            return ((iq2) v).a;
        }
        return wx5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
