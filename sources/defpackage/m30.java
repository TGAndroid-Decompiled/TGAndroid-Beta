package defpackage;
public final class m30 extends Exception {
    public m30(String str, j30 j30Var) {
        super(str + " " + j30Var);
    }

    public m30(j30 j30Var) {
        this("Unhandled input format:", j30Var);
    }
}
