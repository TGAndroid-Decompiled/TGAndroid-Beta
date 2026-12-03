package defpackage;

import android.app.Activity;
public final class o20 extends mc9 {
    public boolean f3;
    public final g30 g3;

    public o20(g30 g30Var, Activity activity) {
        super(activity, null);
        this.g3 = g30Var;
    }

    @Override
    public final boolean I0(float f) {
        g30 g30Var = this.g3;
        if (f < g30Var.t1.getY() - g30Var.n1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        g30 g30Var = this.g3;
        int i5 = g30Var.h2;
        if (i5 != -1 && !g30Var.i1.o0) {
            this.f3 = true;
            g30Var.o1.g1(i5, g30Var.i2 - g30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            g30Var.h2 = -1;
        } else if (g30Var.g2) {
            g30Var.g2 = false;
            this.f3 = true;
            if (g30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.f3 = false;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.f3) {
            return;
        }
        super.requestLayout();
    }
}
