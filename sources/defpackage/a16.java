package defpackage;
public final class a16 extends gc1 {
    public final j16 r;

    public a16(gz2 gz2Var, j16 j16Var) {
        super(1, gz2Var);
        this.r = j16Var;
    }

    @Override
    public final Throwable p(j16 j16Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof c16) && (c = ((c16) v).c()) != null) {
            return c;
        }
        if (v instanceof yr2) {
            return ((yr2) v).a;
        }
        return j16Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
