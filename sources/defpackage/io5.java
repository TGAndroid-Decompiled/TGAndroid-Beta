package defpackage;

import android.view.View;
public final class io5 implements jz4, ve, s78 {
    public final byte a;
    public final vo5 b;

    public io5(vo5 vo5Var, byte b) {
        this.a = b;
        this.b = vo5Var;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        int i = an.J0(w9fVar, false).d;
        vo5 vo5Var = this.b;
        vo5Var.q0 = i;
        za1 za1Var = vo5Var.J;
        if (za1Var != null) {
            za1Var.setPadding(0, 0, 0, i);
        }
        vo5Var.t0();
        vo5Var.r0();
        return w9f.b;
    }

    @Override
    public final void a(int i) {
        vo5 vo5Var = this.b;
        vo5Var.b.a(Math.min(i, vo5Var.g0));
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        vo5 vo5Var = this.b;
        switch (b) {
            case 1:
                vo5Var.A0();
                return;
            default:
                vo5Var.finishFragment();
                return;
        }
    }
}
