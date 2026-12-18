package defpackage;

import android.app.Activity;
public final class h30 extends bn9 {
    public boolean j3;
    public final z30 k3;

    public h30(z30 z30Var, Activity activity) {
        super(activity, null);
        this.k3 = z30Var;
    }

    @Override
    public final boolean K0(float f) {
        z30 z30Var = this.k3;
        if (f < z30Var.w1.getY() - z30Var.q1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        z30 z30Var = this.k3;
        int i5 = z30Var.k2;
        if (i5 != -1 && !z30Var.l1.r0) {
            this.j3 = true;
            z30Var.r1.g1(i5, z30Var.l2 - z30Var.q1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.j3 = false;
            z30Var.k2 = -1;
        } else if (z30Var.j2) {
            z30Var.j2 = false;
            this.j3 = true;
            if (z30Var.H0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.j3 = false;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.j3) {
            return;
        }
        super.requestLayout();
    }
}
