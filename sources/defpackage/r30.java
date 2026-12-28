package defpackage;

import android.app.Activity;
public final class r30 extends kf9 {
    public boolean i3;
    public final j40 j3;

    public r30(j40 j40Var, Activity activity) {
        super(activity, null);
        this.j3 = j40Var;
    }

    @Override
    public final boolean L0(float f) {
        j40 j40Var = this.j3;
        if (f < j40Var.w1.getY() - j40Var.q1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        j40 j40Var = this.j3;
        int i5 = j40Var.k2;
        if (i5 != -1 && !j40Var.l1.r0) {
            this.i3 = true;
            j40Var.r1.g1(i5, j40Var.l2 - j40Var.q1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.i3 = false;
            j40Var.k2 = -1;
        } else if (j40Var.j2) {
            j40Var.j2 = false;
            this.i3 = true;
            if (j40Var.I0(true)) {
                super.onLayout(false, i, i2, i3, i4);
            }
            this.i3 = false;
        }
    }

    @Override
    public final void requestLayout() {
        if (this.i3) {
            return;
        }
        super.requestLayout();
    }
}
