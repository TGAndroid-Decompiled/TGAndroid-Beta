package defpackage;
public final class kb1 extends b4 {
    public final lb1 n;

    public kb1(lb1 lb1Var) {
        this.n = lb1Var;
    }

    @Override
    public final String i() {
        jb1 jb1Var = (jb1) this.n.a.get();
        if (jb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + jb1Var.a + "]";
    }
}
