package defpackage;
public final class ly5 extends jb1 {
    public final uy5 r;

    public ly5(dy2 dy2Var, uy5 uy5Var) {
        super(1, dy2Var);
        this.r = uy5Var;
    }

    @Override
    public final Throwable p(uy5 uy5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof ny5) && (c = ((ny5) v).c()) != null) {
            return c;
        }
        if (v instanceof br2) {
            return ((br2) v).a;
        }
        return uy5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
