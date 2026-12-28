package defpackage;
public final class p40 extends Exception {
    public final m40 a;

    public p40(String str, m40 m40Var) {
        super(str + " " + m40Var);
        this.a = m40Var;
    }

    public p40(m40 m40Var) {
        this("Unhandled input format:", m40Var);
    }
}
