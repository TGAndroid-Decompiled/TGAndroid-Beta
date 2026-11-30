package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class a04 extends l99 {
    public boolean f3;
    public boolean g3;
    public final x24 h3;

    public a04(x24 x24Var, Context context) {
        super(context, null);
        this.h3 = x24Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ax2 e = ax2.e();
        x24 x24Var = this.h3;
        boolean h = e.h(motionEvent, x24Var.i0, x24Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x24 x24Var = this.h3;
        if (x24Var.r0 && x24Var.o0.H > 1) {
            this.f3 = true;
            x24Var.j0.g1(0, 0);
            x24Var.p0.setVisibility(0);
            x24Var.q0.k(0, 0);
            x24Var.r0 = false;
            this.f3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x24Var.k(true);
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
