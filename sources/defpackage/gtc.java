package defpackage;
public final class gtc extends UnsupportedOperationException {
    public final lf4 a;

    public gtc(lf4 lf4Var) {
        this.a = lf4Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
