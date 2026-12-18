package defpackage;
public final class p68 implements xc1 {
    public final vx4 a;
    public final q68 b;

    public p68(q68 q68Var, vx4 vx4Var) {
        this.b = q68Var;
        this.a = vx4Var;
    }

    @Override
    public final void cancel() {
        q68 q68Var = this.b;
        lt ltVar = q68Var.b;
        vx4 vx4Var = this.a;
        ltVar.remove(vx4Var);
        if (j36.a(q68Var.c, vx4Var)) {
            vx4Var.a();
            q68Var.c = null;
        }
        vx4Var.b.remove(this);
        vz4 vz4Var = vx4Var.c;
        if (vz4Var != null) {
            vz4Var.invoke();
        }
        vx4Var.c = null;
    }
}
