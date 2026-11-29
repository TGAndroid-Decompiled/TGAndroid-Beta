package defpackage;
public final class fx5 extends xb1 {
    public final ox5 r;

    public fx5(fy2 fy2Var, ox5 ox5Var) {
        super(1, fy2Var);
        this.r = ox5Var;
    }

    @Override
    public final Throwable p(ox5 ox5Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof hx5) && (c = ((hx5) v).c()) != null) {
            return c;
        }
        if (v instanceof er2) {
            return ((er2) v).a;
        }
        return ox5Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
