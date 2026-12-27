package defpackage;
public final class e50 extends Exception {
    public final b50 a;

    public e50(String str, b50 b50Var) {
        super(str + " " + b50Var);
        this.a = b50Var;
    }

    public e50(b50 b50Var) {
        this("Unhandled input format:", b50Var);
    }
}
