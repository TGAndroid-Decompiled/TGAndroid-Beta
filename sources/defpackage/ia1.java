package defpackage;
public final class ia1 extends b4 {
    public final ja1 n;

    public ia1(ja1 ja1Var) {
        this.n = ja1Var;
    }

    @Override
    public final String i() {
        ha1 ha1Var = (ha1) this.n.a.get();
        if (ha1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + ha1Var.a + "]";
    }
}
