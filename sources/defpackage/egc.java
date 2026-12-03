package defpackage;
public final class egc extends UnsupportedOperationException {
    public final bb4 a;

    public egc(bb4 bb4Var) {
        this.a = bb4Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
