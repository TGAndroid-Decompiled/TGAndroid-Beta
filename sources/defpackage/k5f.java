package defpackage;
public final class k5f extends UnsupportedOperationException {
    public final sc4 a;

    public k5f(sc4 sc4Var) {
        this.a = sc4Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
