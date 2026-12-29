package defpackage;
public final class b9f extends UnsupportedOperationException {
    public final tc4 a;

    public b9f(tc4 tc4Var) {
        this.a = tc4Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
