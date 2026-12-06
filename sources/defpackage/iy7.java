package defpackage;
public final class iy7 implements yb1 {
    public final gt4 a;
    public final jy7 b;

    public iy7(jy7 jy7Var, gt4 gt4Var) {
        this.b = jy7Var;
        this.a = gt4Var;
    }

    @Override
    public final void cancel() {
        jy7 jy7Var = this.b;
        ct ctVar = jy7Var.b;
        gt4 gt4Var = this.a;
        ctVar.remove(gt4Var);
        if (dw5.a(jy7Var.c, gt4Var)) {
            gt4Var.a();
            jy7Var.c = null;
        }
        gt4Var.b.remove(this);
        yu4 yu4Var = gt4Var.c;
        if (yu4Var != null) {
            yu4Var.invoke();
        }
        gt4Var.c = null;
    }
}
