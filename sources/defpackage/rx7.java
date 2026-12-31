package defpackage;
public final class rx7 implements t66, ub1 {
    public final o66 a;
    public final gs4 b;
    public sx7 c;
    public final tx7 d;

    public rx7(tx7 tx7Var, o66 o66Var, gs4 gs4Var) {
        gs4Var.getClass();
        this.d = tx7Var;
        this.a = o66Var;
        this.b = gs4Var;
        o66Var.a(this);
    }

    @Override
    public final void b(w66 w66Var, m66 m66Var) {
        if (m66Var == m66.ON_START) {
            tx7 tx7Var = this.d;
            wt wtVar = tx7Var.b;
            gs4 gs4Var = this.b;
            wtVar.addLast(gs4Var);
            sx7 sx7Var = new sx7(tx7Var, gs4Var);
            gs4Var.b.add(sx7Var);
            tx7Var.c();
            gs4Var.c = new q03(0, tx7Var, tx7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = sx7Var;
        } else if (m66Var == m66.ON_STOP) {
            sx7 sx7Var2 = this.c;
            if (sx7Var2 != null) {
                sx7Var2.cancel();
            }
        } else if (m66Var == m66.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        sx7 sx7Var = this.c;
        if (sx7Var != null) {
            sx7Var.cancel();
        }
        this.c = null;
    }
}
