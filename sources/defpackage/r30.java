package defpackage;
public final class r30 extends Exception {
    public r30(String str, o30 o30Var) {
        super(str + " " + o30Var);
    }

    public r30(o30 o30Var) {
        this("Unhandled input format:", o30Var);
    }
}
