package defpackage;
public final class a28 implements jc1 {
    public final uu4 a;
    public final b28 b;

    public a28(b28 b28Var, uu4 uu4Var) {
        this.b = b28Var;
        this.a = uu4Var;
    }

    @Override
    public final void cancel() {
        b28 b28Var = this.b;
        vt vtVar = b28Var.b;
        uu4 uu4Var = this.a;
        vtVar.remove(uu4Var);
        if (vy5.a(b28Var.c, uu4Var)) {
            uu4Var.a();
            b28Var.c = null;
        }
        uu4Var.b.remove(this);
        vw4 vw4Var = uu4Var.c;
        if (vw4Var != null) {
            vw4Var.invoke();
        }
        uu4Var.c = null;
    }
}
