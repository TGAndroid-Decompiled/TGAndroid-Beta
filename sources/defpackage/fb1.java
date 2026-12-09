package defpackage;
public final class fb1 extends b4 {
    public final gb1 n;

    public fb1(gb1 gb1Var) {
        this.n = gb1Var;
    }

    @Override
    public final String i() {
        eb1 eb1Var = (eb1) this.n.a.get();
        if (eb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + eb1Var.a + "]";
    }
}
