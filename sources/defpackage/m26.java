package defpackage;
public final class m26 extends lc1 {
    public final v26 r;

    public m26(uy2 uy2Var, v26 v26Var) {
        super(1, uy2Var);
        this.r = v26Var;
    }

    @Override
    public final Throwable p(v26 v26Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof o26) && (c = ((o26) v).c()) != null) {
            return c;
        }
        if (v instanceof ur2) {
            return ((ur2) v).a;
        }
        return v26Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
