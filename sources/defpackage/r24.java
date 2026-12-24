package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class r24 extends bi9 {
    public boolean f3;
    public boolean g3;
    public final n54 h3;

    public r24(n54 n54Var, Context context) {
        super(context, null);
        this.h3 = n54Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        fz2 e = fz2.e();
        n54 n54Var = this.h3;
        boolean h = e.h(motionEvent, n54Var.i0, n54Var.g2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        n54 n54Var = this.h3;
        if (n54Var.r0 && n54Var.o0.H > 1) {
            this.f3 = true;
            n54Var.j0.g1(0, 0);
            n54Var.p0.setVisibility(0);
            n54Var.q0.k(0, 0);
            n54Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        n54Var.k(true);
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
