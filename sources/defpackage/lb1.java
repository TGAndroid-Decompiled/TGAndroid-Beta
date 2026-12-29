package defpackage;
public final class lb1 extends b4 {
    public final mb1 n;

    public lb1(mb1 mb1Var) {
        this.n = mb1Var;
    }

    @Override
    public final String i() {
        kb1 kb1Var = (kb1) this.n.a.get();
        if (kb1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + kb1Var.a + "]";
    }
}
