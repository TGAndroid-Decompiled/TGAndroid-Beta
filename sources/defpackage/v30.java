package defpackage;
public final class v30 extends Exception {
    public v30(String str, s30 s30Var) {
        super(str + " " + s30Var);
    }

    public v30(s30 s30Var) {
        this("Unhandled input format:", s30Var);
    }
}
