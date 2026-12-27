package defpackage;
public final class e86 extends td1 {
    public final n86 r;

    public e86(p13 p13Var, n86 n86Var) {
        super(1, p13Var);
        this.r = n86Var;
    }

    @Override
    public final Throwable p(n86 n86Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof g86) && (c = ((g86) v).c()) != null) {
            return c;
        }
        if (v instanceof ju2) {
            return ((ju2) v).a;
        }
        return n86Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
