package defpackage;

import android.app.Activity;
public final class a20 extends ub9 {
    public boolean f3;
    public final s20 g3;

    public a20(s20 s20Var, Activity activity) {
        super(activity, null);
        this.g3 = s20Var;
    }

    @Override
    public final boolean I0(float f) {
        s20 s20Var = this.g3;
        if (f < s20Var.t1.getY() - s20Var.n1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        s20 s20Var = this.g3;
        int i5 = s20Var.h2;
        if (i5 != -1 && !s20Var.i1.o0) {
            this.f3 = true;
            s20Var.o1.g1(i5, s20Var.i2 - s20Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            s20Var.h2 = -1;
        } else if (s20Var.g2) {
            s20Var.g2 = false;
            this.f3 = true;
            if (s20Var.H0(true)) {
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
