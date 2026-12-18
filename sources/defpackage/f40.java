package defpackage;
public final class f40 extends Exception {
    public final c40 a;

    public f40(String str, c40 c40Var) {
        super(str + " " + c40Var);
        this.a = c40Var;
    }

    public f40(c40 c40Var) {
        this("Unhandled input format:", c40Var);
    }
}
