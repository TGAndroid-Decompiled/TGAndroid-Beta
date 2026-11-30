package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class d04 extends ra9 {
    public boolean f3;
    public boolean g3;
    public final a34 h3;

    public d04(a34 a34Var, Context context) {
        super(context, null);
        this.h3 = a34Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        cx2 e = cx2.e();
        a34 a34Var = this.h3;
        boolean h = e.h(motionEvent, a34Var.i0, a34Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a34 a34Var = this.h3;
        if (a34Var.r0 && a34Var.o0.H > 1) {
            this.f3 = true;
            a34Var.j0.g1(0, 0);
            a34Var.p0.setVisibility(0);
            a34Var.q0.k(0, 0);
            a34Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        a34Var.k(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.g3) {
            this.h3.o0.f();
            this.g3 = true;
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
