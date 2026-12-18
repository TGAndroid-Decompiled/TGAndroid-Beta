package defpackage;
public final class e76 extends ad1 {
    public final n76 r;

    public e76(v03 v03Var, n76 n76Var) {
        super(1, v03Var);
        this.r = n76Var;
    }

    @Override
    public final Throwable p(n76 n76Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof g76) && (c = ((g76) v).c()) != null) {
            return c;
        }
        if (v instanceof ot2) {
            return ((ot2) v).a;
        }
        return n76Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
