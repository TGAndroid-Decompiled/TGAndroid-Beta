package defpackage;
public final class sc1 extends b4 {
    public final tc1 n;

    public sc1(tc1 tc1Var) {
        this.n = tc1Var;
    }

    @Override
    public final String i() {
        rc1 rc1Var = (rc1) this.n.a.get();
        if (rc1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + rc1Var.a + "]";
    }
}
