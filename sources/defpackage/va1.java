package defpackage;
public final class va1 extends b4 {
    public final wa1 n;

    public va1(wa1 wa1Var) {
        this.n = wa1Var;
    }

    @Override
    public final String i() {
        ua1 ua1Var = (ua1) this.n.a.get();
        if (ua1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + ua1Var.a + "]";
    }
}
