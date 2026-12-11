package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class c24 extends ye9 {
    public boolean g3;
    public boolean h3;
    public final y44 i3;

    public c24(y44 y44Var, Context context) {
        super(context, null);
        this.i3 = y44Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vy2 e = vy2.e();
        y44 y44Var = this.i3;
        boolean h = e.h(motionEvent, y44Var.i0, y44Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y44 y44Var = this.i3;
        if (y44Var.r0 && y44Var.o0.H > 1) {
            this.g3 = true;
            y44Var.j0.g1(0, 0);
            y44Var.p0.setVisibility(0);
            y44Var.q0.k(0, 0);
            y44Var.r0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        y44Var.k(true);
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
