package defpackage;
public final class o68 implements bf6, xc1 {
    public final we6 a;
    public final vx4 b;
    public p68 c;
    public final q68 d;

    public o68(q68 q68Var, we6 we6Var, vx4 vx4Var) {
        vx4Var.getClass();
        this.d = q68Var;
        this.a = we6Var;
        this.b = vx4Var;
        we6Var.a(this);
    }

    @Override
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        if (ue6Var == ue6.ON_START) {
            q68 q68Var = this.d;
            lt ltVar = q68Var.b;
            vx4 vx4Var = this.b;
            ltVar.addLast(vx4Var);
            p68 p68Var = new p68(q68Var, vx4Var);
            vx4Var.b.add(p68Var);
            q68Var.c();
            vx4Var.c = new e43(0, q68Var, q68.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = p68Var;
        } else if (ue6Var == ue6.ON_STOP) {
            p68 p68Var2 = this.c;
            if (p68Var2 != null) {
                p68Var2.cancel();
            }
        } else if (ue6Var == ue6.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        p68 p68Var = this.c;
        if (p68Var != null) {
            p68Var.cancel();
        }
        this.c = null;
    }
}
