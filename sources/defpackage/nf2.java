package defpackage;

import android.view.View;
public final class nf2 implements mg7, ed, a99, b99 {
    public final byte a;
    public final kg2 b;

    public nf2(kg2 kg2Var, byte b) {
        this.a = b;
        this.b = kg2Var;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        this.b.q0(i, view);
    }

    @Override
    public final boolean e(int i, View view) {
        kg2 kg2Var = this.b;
        if (kg2Var.getParentActivity() != null) {
            r99 adapter = kg2Var.c.getAdapter();
            gg2 gg2Var = kg2Var.a;
            if (adapter == gg2Var) {
                return kg2Var.g0(gg2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void run(long j) {
        this.b.r0(j);
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        kg2 kg2Var = this.b;
        switch (b) {
            case 1:
                kg2Var.x0();
                return;
            default:
                kg2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void u(View view, float f, float f2) {
    }
}
