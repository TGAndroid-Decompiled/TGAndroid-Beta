package defpackage;
public final class vcc extends UnsupportedOperationException {
    public final j94 a;

    public vcc(j94 j94Var) {
        this.a = j94Var;
    }

    @Override
    public final String getMessage() {
        return "Missing ".concat(String.valueOf(this.a));
    }
}
