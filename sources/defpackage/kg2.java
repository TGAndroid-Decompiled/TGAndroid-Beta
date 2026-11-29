package defpackage;

import android.view.View;
public final class kg2 implements ih7, fe, j99, k99 {
    public final byte a;
    public final hh2 b;

    public kg2(hh2 hh2Var, byte b) {
        this.a = b;
        this.b = hh2Var;
    }

    @Override
    public final boolean d(int i, View view) {
        hh2 hh2Var = this.b;
        if (hh2Var.getParentActivity() != null) {
            aa9 adapter = hh2Var.c.getAdapter();
            dh2 dh2Var = hh2Var.a;
            if (adapter == dh2Var) {
                return hh2Var.i0(dh2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        this.b.s0(i, view);
    }

    @Override
    public final void run(long j) {
        this.b.t0(j);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        hh2 hh2Var = this.b;
        switch (b) {
            case 1:
                hh2Var.y0();
                return;
            default:
                hh2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
