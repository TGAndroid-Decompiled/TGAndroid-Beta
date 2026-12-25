package defpackage;
public final class b75 implements Runnable {
    public final byte a;
    public final j75 b;

    public b75(j75 j75Var, byte b) {
        this.a = b;
        this.b = j75Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j75 j75Var = this.b;
        switch (b) {
            case 0:
                qpd qpdVar = j75Var.q1;
                de2 de2Var = j75Var.p1;
                if (de2Var != null) {
                    de2Var.d();
                }
                h75 h75Var = j75Var.B1;
                if (h75Var != null) {
                    h75Var.setTranslationY(-qpdVar.d());
                }
                kp kpVar = j75Var.v1;
                if (kpVar != null) {
                    kpVar.setTranslationY(-qpdVar.d());
                }
                j75Var.z0();
                return;
            case 1:
                j75Var.B1.performClick();
                return;
            case 2:
                j75Var.r1.v1();
                return;
            default:
                j75Var.dismiss();
                return;
        }
    }
}
