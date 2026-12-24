package defpackage;
public final class k26 extends gc1 {
    public final t26 r;

    public k26(nz2 nz2Var, t26 t26Var) {
        super(1, nz2Var);
        this.r = t26Var;
    }

    @Override
    public final Throwable p(t26 t26Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof m26) && (c = ((m26) v).c()) != null) {
            return c;
        }
        if (v instanceof hs2) {
            return ((hs2) v).a;
        }
        return t26Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
