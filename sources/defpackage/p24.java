package defpackage;

import android.content.Context;
import android.view.MotionEvent;
public final class p24 extends ag9 {
    public boolean g3;
    public boolean h3;
    public final m54 i3;

    public p24(m54 m54Var, Context context) {
        super(context, null);
        this.i3 = m54Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        iz2 e = iz2.e();
        m54 m54Var = this.i3;
        boolean h = e.h(motionEvent, m54Var.i0, m54Var.h2, this.o2);
        if (!super.onInterceptTouchEvent(motionEvent) && !h) {
            return false;
        }
        return true;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m54 m54Var = this.i3;
        if (m54Var.r0 && m54Var.o0.H > 1) {
            this.g3 = true;
            m54Var.j0.g1(0, 0);
            m54Var.p0.setVisibility(0);
            m54Var.q0.k(0, 0);
            m54Var.r0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        m54Var.k(true);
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
