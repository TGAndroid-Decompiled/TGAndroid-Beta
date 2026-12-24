package defpackage;
public final class g50 extends Exception {
    public final d50 a;

    public g50(String str, d50 d50Var) {
        super(str + " " + d50Var);
        this.a = d50Var;
    }

    public g50(d50 d50Var) {
        this("Unhandled input format:", d50Var);
    }
}
