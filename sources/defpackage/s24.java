package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class s24 extends gg9 {
    public boolean g3;
    public boolean h3;
    public final p54 i3;

    public s24(p54 p54Var, Context context) {
        super(context, null);
        this.i3 = p54Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        iz2 e = iz2.e();
        p54 p54Var = this.i3;
        boolean h = e.h(motionEvent, p54Var.i0, p54Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p54 p54Var = this.i3;
        if (p54Var.r0 && p54Var.o0.H > 1) {
            this.g3 = true;
            p54Var.j0.g1(0, 0);
            p54Var.p0.setVisibility(0);
            p54Var.q0.k(0, 0);
            p54Var.r0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        p54Var.k(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (!this.h3) {
            this.i3.o0.f();
            this.h3 = true;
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
