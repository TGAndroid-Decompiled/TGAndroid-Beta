package defpackage;
public final class k40 extends Exception {
    public final h40 a;

    public k40(String str, h40 h40Var) {
        super(str + " " + h40Var);
        this.a = h40Var;
    }

    public k40(h40 h40Var) {
        this("Unhandled input format:", h40Var);
    }
}
