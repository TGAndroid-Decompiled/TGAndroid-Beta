package defpackage;
public final class m98 implements re {
    public final byte a;
    public final q98 b;

    public m98(q98 q98Var, byte b) {
        this.a = b;
        this.b = q98Var;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        q98 q98Var = this.b;
        switch (b) {
            case 0:
                q98Var.c(true);
                q98Var.U.V1(null, 0, true);
                return;
            default:
                q98Var.c(true);
                q98Var.U.finishFragment();
                return;
        }
    }
}
