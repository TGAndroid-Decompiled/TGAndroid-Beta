package defpackage;

import android.app.Activity;
public final class t20 extends ce9 {
    public boolean g3;
    public final l30 h3;

    public t20(l30 l30Var, Activity activity) {
        super(activity, null);
        this.h3 = l30Var;
    }

    @Override
    public final boolean J0(float f) {
        l30 l30Var = this.h3;
        if (f < l30Var.t1.getY() - l30Var.n1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        l30 l30Var = this.h3;
        int i5 = l30Var.h2;
        if (i5 != -1 && !l30Var.i1.o0) {
            this.g3 = true;
            l30Var.o1.g1(i5, l30Var.i2 - l30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.g3 = false;
            l30Var.h2 = -1;
        } else if (l30Var.g2) {
            l30Var.g2 = false;
            this.g3 = true;
            if (l30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.g3 = false;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
