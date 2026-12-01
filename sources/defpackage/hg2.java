package defpackage;

import android.view.View;
public final class hg2 implements pi7, ed, fb9, gb9 {
    public final byte a;
    public final eh2 b;

    public hg2(eh2 eh2Var, byte b) {
        this.a = b;
        this.b = eh2Var;
    }

    @Override
    public final boolean c(int i, View view) {
        eh2 eh2Var = this.b;
        if (eh2Var.getParentActivity() != null) {
            yb9 adapter = eh2Var.c.getAdapter();
            ah2 ah2Var = eh2Var.a;
            if (adapter == ah2Var) {
                return eh2Var.h0(ah2Var.E(i), false, view);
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
        this.b.r0(i, view);
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        eh2 eh2Var = this.b;
        switch (b) {
            case 1:
                eh2Var.x0();
                return;
            default:
                eh2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.s0(j);
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
