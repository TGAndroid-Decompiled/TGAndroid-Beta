package defpackage;
public final class e75 implements Runnable {
    public final byte a;
    public final m75 b;

    public e75(m75 m75Var, byte b) {
        this.a = b;
        this.b = m75Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m75 m75Var = this.b;
        switch (b) {
            case 0:
                zqd zqdVar = m75Var.p1;
                ee2 ee2Var = m75Var.o1;
                if (ee2Var != null) {
                    ee2Var.d();
                }
                k75 k75Var = m75Var.A1;
                if (k75Var != null) {
                    k75Var.setTranslationY(-zqdVar.d());
                }
                kp kpVar = m75Var.u1;
                if (kpVar != null) {
                    kpVar.setTranslationY(-zqdVar.d());
                }
                m75Var.z0();
                return;
            case 1:
                m75Var.A1.performClick();
                return;
            case 2:
                m75Var.q1.v1();
                return;
            default:
                m75Var.dismiss();
                return;
        }
    }
}
