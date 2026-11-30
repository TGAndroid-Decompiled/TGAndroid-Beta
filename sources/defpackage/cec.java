package defpackage;
public final class cec extends UnsupportedOperationException {
    public final l94 a;

    public cec(l94 l94Var) {
        this.a = l94Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
