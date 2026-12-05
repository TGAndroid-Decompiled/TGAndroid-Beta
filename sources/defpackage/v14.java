package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class v14 extends td9 {
    public boolean f3;
    public boolean g3;
    public final s44 h3;

    public v14(s44 s44Var, Context context) {
        super(context, null);
        this.h3 = s44Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        oy2 e = oy2.e();
        s44 s44Var = this.h3;
        boolean h = e.h(motionEvent, s44Var.i0, s44Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s44 s44Var = this.h3;
        if (s44Var.r0 && s44Var.o0.H > 1) {
            this.f3 = true;
            s44Var.j0.g1(0, 0);
            s44Var.p0.setVisibility(0);
            s44Var.q0.k(0, 0);
            s44Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        s44Var.k(true);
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
