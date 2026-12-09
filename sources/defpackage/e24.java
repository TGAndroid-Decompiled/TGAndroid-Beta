package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class e24 extends hf9 {
    public boolean g3;
    public boolean h3;
    public final a54 i3;

    public e24(a54 a54Var, Context context) {
        super(context, null);
        this.i3 = a54Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yy2 e = yy2.e();
        a54 a54Var = this.i3;
        boolean h = e.h(motionEvent, a54Var.i0, a54Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a54 a54Var = this.i3;
        if (a54Var.r0 && a54Var.o0.H > 1) {
            this.g3 = true;
            a54Var.j0.g1(0, 0);
            a54Var.p0.setVisibility(0);
            a54Var.q0.k(0, 0);
            a54Var.r0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        a54Var.k(true);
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
