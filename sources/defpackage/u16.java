package defpackage;
public final class u16 extends jc1 {
    public final d26 r;

    public u16(qz2 qz2Var, d26 d26Var) {
        super(1, qz2Var);
        this.r = d26Var;
    }

    @Override
    public final Throwable p(d26 d26Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof w16) && (c = ((w16) v).c()) != null) {
            return c;
        }
        if (v instanceof js2) {
            return ((js2) v).a;
        }
        return d26Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
