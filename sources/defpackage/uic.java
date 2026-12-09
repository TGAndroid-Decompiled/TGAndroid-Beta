package defpackage;
public final class uic extends UnsupportedOperationException {
    public final ib4 a;

    public uic(ib4 ib4Var) {
        this.a = ib4Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
