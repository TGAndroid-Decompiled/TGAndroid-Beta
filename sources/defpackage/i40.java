package defpackage;

import android.app.Activity;
public final class i40 extends un9 {
    public boolean i3;
    public final a50 j3;

    public i40(a50 a50Var, Activity activity) {
        super(activity, null);
        this.j3 = a50Var;
    }

    @Override
    public final boolean L0(float f) {
        a50 a50Var = this.j3;
        if (f < a50Var.w1.getY() - a50Var.q1.getTop()) {
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        a50 a50Var = this.j3;
        int i5 = a50Var.k2;
        if (i5 != -1 && !a50Var.l1.r0) {
            this.i3 = true;
            a50Var.r1.g1(i5, a50Var.l2 - a50Var.q1.getPaddingTop());
            super.onLayout(false, i, i2, i3, i4);
            this.i3 = false;
            a50Var.k2 = -1;
        } else if (a50Var.j2) {
            a50Var.j2 = false;
            this.i3 = true;
            if (a50Var.I0(true)) {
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
