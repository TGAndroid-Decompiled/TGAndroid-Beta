package defpackage;

import android.view.View;
public final class ag5 implements ws4, te, lx7 {
    public final byte a;
    public final mg5 b;

    public ag5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override
    public final qbg V0(View view, qbg qbgVar) {
        int i = pm.J0(qbgVar, false).d;
        mg5 mg5Var = this.b;
        mg5Var.q0 = i;
        b10 b10Var = mg5Var.J;
        if (b10Var != null) {
            b10Var.setPadding(0, 0, 0, i);
        }
        mg5Var.s0();
        mg5Var.q0();
        return qbg.b;
    }

    @Override
    public final void a(int i) {
        mg5 mg5Var = this.b;
        mg5Var.b.a(Math.min(i, mg5Var.g0));
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 1:
                mg5Var.z0();
                return;
            default:
                mg5Var.finishFragment();
                return;
        }
    }
}
