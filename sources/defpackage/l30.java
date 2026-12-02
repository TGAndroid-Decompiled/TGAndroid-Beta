package defpackage;
public final class l30 extends Exception {
    public l30(String str, i30 i30Var) {
        super(str + " " + i30Var);
    }

    public l30(i30 i30Var) {
        this("Unhandled input format:", i30Var);
    }
}
