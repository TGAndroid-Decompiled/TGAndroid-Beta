package defpackage;
public final class thc extends UnsupportedOperationException {
    public final ab4 a;

    public thc(ab4 ab4Var) {
        this.a = ab4Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
