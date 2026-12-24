package defpackage;
public final class oh8 implements we {
    public final byte a;
    public final sh8 b;

    public oh8(sh8 sh8Var, byte b) {
        this.a = b;
        this.b = sh8Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        sh8 sh8Var = this.b;
        switch (b) {
            case 0:
                sh8Var.c(true);
                sh8Var.U.V1(null, 0, true);
                return;
            default:
                sh8Var.c(true);
                sh8Var.U.finishFragment();
                return;
        }
    }
}
