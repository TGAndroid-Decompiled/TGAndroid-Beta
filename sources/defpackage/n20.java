package defpackage;

import android.app.Activity;
public final class n20 extends lc9 {
    public boolean f3;
    public final f30 g3;

    public n20(f30 f30Var, Activity activity) {
        super(activity, null);
        this.g3 = f30Var;
    }

    @Override
    public final boolean I0(float f) {
        f30 f30Var = this.g3;
        if (f < f30Var.t1.getY() - f30Var.n1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        f30 f30Var = this.g3;
        int i5 = f30Var.h2;
        if (i5 != -1 && !f30Var.i1.o0) {
            this.f3 = true;
            f30Var.o1.g1(i5, f30Var.i2 - f30Var.n1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.f3 = false;
            f30Var.h2 = -1;
        } else if (f30Var.g2) {
            f30Var.g2 = false;
            this.f3 = true;
            if (f30Var.H0(true)) {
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
