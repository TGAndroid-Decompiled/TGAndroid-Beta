package defpackage;

import android.view.View;
public final class of2 implements ph7, fd, ga9, ha9 {
    public final byte a;
    public final lg2 b;

    public of2(lg2 lg2Var, byte b) {
        this.a = b;
        this.b = lg2Var;
    }

    @Override
    public final boolean d(int i, View view) {
        lg2 lg2Var = this.b;
        if (lg2Var.getParentActivity() != null) {
            xa9 adapter = lg2Var.c.getAdapter();
            hg2 hg2Var = lg2Var.a;
            if (adapter == hg2Var) {
                return lg2Var.h0(hg2Var.E(i), false, view);
            }
        }
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        this.b.r0(i, view);
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    @Override
    public final void run(long j) {
        this.b.s0(j);
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        lg2 lg2Var = this.b;
        switch (b) {
            case 1:
                lg2Var.x0();
                return;
            default:
                lg2Var.finishFragment();
                return;
        }
    }

    @Override
    public final void m(View view, float f, float f2) {
    }
}
