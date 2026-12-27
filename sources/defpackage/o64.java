package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class o64 extends oo9 {
    public boolean i3;
    public boolean j3;
    public final j94 k3;

    public o64(j94 j94Var, Context context) {
        super(context, null);
        this.k3 = j94Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h13 e = h13.e();
        j94 j94Var = this.k3;
        boolean h = e.h(motionEvent, j94Var.l0, j94Var.j2, this.r2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        j94 j94Var = this.k3;
        if (j94Var.u0 && j94Var.r0.K > 1) {
            this.i3 = true;
            j94Var.m0.g1(0, 0);
            j94Var.s0.setVisibility(0);
            j94Var.t0.k(0, 0);
            j94Var.u0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        j94Var.k(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.j3) {
            this.k3.r0.f();
            this.j3 = true;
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
