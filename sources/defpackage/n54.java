package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class n54 extends bn9 {
    public boolean j3;
    public boolean k3;
    public final i84 l3;

    public n54(i84 i84Var, Context context) {
        super(context, null);
        this.l3 = i84Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        n03 e = n03.e();
        i84 i84Var = this.l3;
        boolean h = e.h(motionEvent, i84Var.l0, i84Var.j2, this.r2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i84 i84Var = this.l3;
        if (i84Var.u0 && i84Var.r0.K > 1) {
            this.j3 = true;
            i84Var.m0.g1(0, 0);
            i84Var.s0.setVisibility(0);
            i84Var.t0.k(0, 0);
            i84Var.u0 = false;
            this.j3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        i84Var.k(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.k3) {
            this.l3.r0.f();
            this.k3 = true;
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
