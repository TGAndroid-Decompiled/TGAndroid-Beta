package defpackage;

import android.view.View;
public final class pi2 implements mr7, wd, qm9, rm9 {
    public final byte a;
    public final mj2 b;

    public pi2(mj2 mj2Var, byte b) {
        this.a = b;
        this.b = mj2Var;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final boolean d(int i, View view) {
        mj2 mj2Var = this.b;
        if (mj2Var.getParentActivity() != null) {
            gn9 adapter = mj2Var.c.getAdapter();
            ij2 ij2Var = mj2Var.a;
            if (adapter == ij2Var) {
                return mj2Var.p0(ij2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        this.b.A0(i, view);
    }

    @Override
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        mj2 mj2Var = this.b;
        switch (b) {
            case 1:
                mj2Var.G0();
                return;
            default:
                mj2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void run(long j) {
        this.b.B0(j);
    }

    @Override
    public final void y(View view, float f, float f2) {
    }
}
