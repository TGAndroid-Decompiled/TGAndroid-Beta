package defpackage;

import android.view.View;
public final class lf2 implements qi7, te, gb9, hb9 {
    public final byte a;
    public final ig2 b;

    public lf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        this.b.z0(i, view);
    }

    @Override
    public final boolean f(int i, View view) {
        ig2 ig2Var = this.b;
        if (ig2Var.getParentActivity() != null) {
            vb9 adapter = ig2Var.c.getAdapter();
            eg2 eg2Var = ig2Var.a;
            if (adapter == eg2Var) {
                return ig2Var.p0(eg2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        ig2 ig2Var = this.b;
        switch (b) {
            case 1:
                ig2Var.F0();
                return;
            default:
                ig2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.A0(j);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void o(View view, float f, float f2) {
    }
}
