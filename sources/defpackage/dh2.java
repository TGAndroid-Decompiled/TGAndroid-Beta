package defpackage;

import android.view.View;
public final class dh2 implements gl7, vd, we9, xe9 {
    public final byte a;
    public final ai2 b;

    public dh2(ai2 ai2Var, byte b) {
        this.a = b;
        this.b = ai2Var;
    }

    @Override
    public final void c(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override
    public final boolean d(int i, View view) {
        ai2 ai2Var = this.b;
        if (ai2Var.getParentActivity() != null) {
            mf9 adapter = ai2Var.c.getAdapter();
            wh2 wh2Var = ai2Var.a;
            if (adapter == wh2Var) {
                return ai2Var.i0(wh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        ai2 ai2Var = this.b;
        switch (b) {
            case 1:
                ai2Var.y0();
                return;
            default:
                ai2Var.finishFragment();
                return;
        }
    }

    @Override
    public final boolean p0(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override
    public final void Q(View view, float f, float f2) {
    }
}
