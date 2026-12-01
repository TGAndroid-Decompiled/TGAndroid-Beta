package defpackage;
public final class my5 extends jb1 {
    public final vy5 r;

    public my5(dy2 dy2Var, vy5 vy5Var) {
        super(1, dy2Var);
        this.r = vy5Var;
    }

    @Override
    public final Throwable p(vy5 vy5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof oy5) && (c = ((oy5) v).c()) != null) {
            return c;
        }
        if (v instanceof br2) {
            return ((br2) v).a;
        }
        return vy5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
