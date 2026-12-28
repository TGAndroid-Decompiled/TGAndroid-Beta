package defpackage;
public final class j08 implements ic1 {
    public final tu4 a;
    public final k08 b;

    public j08(k08 k08Var, tu4 tu4Var) {
        this.b = k08Var;
        this.a = tu4Var;
    }

    @Override
    public final void cancel() {
        k08 k08Var = this.b;
        vt vtVar = k08Var.b;
        tu4 tu4Var = this.a;
        vtVar.remove(tu4Var);
        if (uy5.a(k08Var.c, tu4Var)) {
            tu4Var.a();
            k08Var.c = null;
        }
        tu4Var.b.remove(this);
        uw4 uw4Var = tu4Var.c;
        if (uw4Var != null) {
            uw4Var.invoke();
        }
        tu4Var.c = null;
    }
}
