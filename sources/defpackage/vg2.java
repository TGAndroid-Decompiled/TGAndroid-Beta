package defpackage;

import android.view.View;
public final class vg2 implements jj7, nd, bc9, cc9 {
    public final byte a;
    public final sh2 b;

    public vg2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override
    public final boolean c(int i, View view) {
        sh2 sh2Var = this.b;
        if (sh2Var.getParentActivity() != null) {
            sc9 adapter = sh2Var.c.getAdapter();
            oh2 oh2Var = sh2Var.a;
            if (adapter == oh2Var) {
                return sh2Var.i0(oh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 1:
                sh2Var.y0();
                return;
            default:
                sh2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override
    public final void J(View view, float f, float f2) {
    }
}
