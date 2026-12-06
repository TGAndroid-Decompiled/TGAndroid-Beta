package defpackage;
public final class ab1 extends b4 {
    public final bb1 n;

    public ab1(bb1 bb1Var) {
        this.n = bb1Var;
    }

    @Override
    public final String i() {
        za1 za1Var = (za1) this.n.a.get();
        if (za1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + za1Var.a + "]";
    }
}
