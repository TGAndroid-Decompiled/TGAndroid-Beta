package defpackage;

import android.view.View;
public final class ug2 implements uj7, nd, id9, jd9 {
    public final byte a;
    public final rh2 b;

    public ug2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override
    public final boolean c(int i, View view) {
        rh2 rh2Var = this.b;
        if (rh2Var.getParentActivity() != null) {
            yd9 adapter = rh2Var.c.getAdapter();
            nh2 nh2Var = rh2Var.a;
            if (adapter == nh2Var) {
                return rh2Var.i0(nh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        rh2 rh2Var = this.b;
        switch (b) {
            case 1:
                rh2Var.y0();
                return;
            default:
                rh2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override
    public final void H(View view, float f, float f2) {
    }
}
