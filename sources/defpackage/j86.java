package defpackage;
public final class j86 extends xd1 {
    public final s86 r;

    public j86(v13 v13Var, s86 s86Var) {
        super(1, v13Var);
        this.r = s86Var;
    }

    @Override
    public final Throwable p(s86 s86Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof l86) && (c = ((l86) v).c()) != null) {
            return c;
        }
        if (v instanceof pu2) {
            return ((pu2) v).a;
        }
        return s86Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
