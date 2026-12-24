package defpackage;
public final class m86 extends zd1 {
    public final v86 r;

    public m86(x13 x13Var, v86 v86Var) {
        super(1, x13Var);
        this.r = v86Var;
    }

    @Override
    public final Throwable p(v86 v86Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof o86) && (c = ((o86) v).c()) != null) {
            return c;
        }
        if (v instanceof ru2) {
            return ((ru2) v).a;
        }
        return v86Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
