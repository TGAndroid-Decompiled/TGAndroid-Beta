package defpackage;
public final class i08 implements aa6, ic1 {
    public final v96 a;
    public final tu4 b;
    public j08 c;
    public final k08 d;

    public i08(k08 k08Var, v96 v96Var, tu4 tu4Var) {
        tu4Var.getClass();
        this.d = k08Var;
        this.a = v96Var;
        this.b = tu4Var;
        v96Var.a(this);
    }

    @Override
    public final void b(da6 da6Var, t96 t96Var) {
        if (t96Var == t96.ON_START) {
            k08 k08Var = this.d;
            vt vtVar = k08Var.b;
            tu4 tu4Var = this.b;
            vtVar.addLast(tu4Var);
            j08 j08Var = new j08(k08Var, tu4Var);
            tu4Var.b.add(j08Var);
            k08Var.c();
            tu4Var.c = new e23(0, k08Var, k08.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = j08Var;
        } else if (t96Var == t96.ON_STOP) {
            j08 j08Var2 = this.c;
            if (j08Var2 != null) {
                j08Var2.cancel();
            }
        } else if (t96Var == t96.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        j08 j08Var = this.c;
        if (j08Var != null) {
            j08Var.cancel();
        }
        this.c = null;
    }
}
