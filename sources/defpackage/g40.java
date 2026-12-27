package defpackage;

import android.app.Activity;
public final class g40 extends oo9 {
    public boolean i3;
    public final y40 j3;

    public g40(y40 y40Var, Activity activity) {
        super(activity, null);
        this.j3 = y40Var;
    }

    @Override
    public final boolean L0(float f) {
        y40 y40Var = this.j3;
        if (f < y40Var.w1.getY() - y40Var.q1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        y40 y40Var = this.j3;
        int i5 = y40Var.k2;
        if (i5 != -1 && !y40Var.l1.r0) {
            this.i3 = true;
            y40Var.r1.g1(i5, y40Var.l2 - y40Var.q1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.i3 = false;
            y40Var.k2 = -1;
        } else if (y40Var.j2) {
            y40Var.j2 = false;
            this.i3 = true;
            if (y40Var.I0(true)) {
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
