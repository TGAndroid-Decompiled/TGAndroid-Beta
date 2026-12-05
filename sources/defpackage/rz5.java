package defpackage;
public final class rz5 extends wb1 {
    public final a06 r;

    public rz5(wy2 wy2Var, a06 a06Var) {
        super(1, wy2Var);
        this.r = a06Var;
    }

    @Override
    public final Throwable p(a06 a06Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof tz5) && (c = ((tz5) v).c()) != null) {
            return c;
        }
        if (v instanceof pr2) {
            return ((pr2) v).a;
        }
        return a06Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
