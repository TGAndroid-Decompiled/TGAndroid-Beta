package defpackage;
public final class aic extends UnsupportedOperationException {
    public final eb4 a;

    public aic(eb4 eb4Var) {
        this.a = eb4Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
