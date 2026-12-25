package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class s64 extends un9 {
    public boolean i3;
    public boolean j3;
    public final n94 k3;

    public s64(n94 n94Var, Context context) {
        super(context, null);
        this.k3 = n94Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n13 e = n13.e();
        n94 n94Var = this.k3;
        boolean h = e.h(motionEvent, n94Var.l0, n94Var.j2, this.r2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n94 n94Var = this.k3;
        if (n94Var.u0 && n94Var.r0.K > 1) {
            this.i3 = true;
            n94Var.m0.g1(0, 0);
            n94Var.s0.setVisibility(0);
            n94Var.t0.k(0, 0);
            n94Var.u0 = false;
            this.i3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n94Var.k(true);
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
