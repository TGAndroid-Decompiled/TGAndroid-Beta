package defpackage;
public final class ib1 extends b4 {
    public final jb1 n;

    public ib1(jb1 jb1Var) {
        this.n = jb1Var;
    }

    @Override
    public final String i() {
        hb1 hb1Var = (hb1) this.n.a.get();
        if (hb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + hb1Var.a + "]";
    }
}
