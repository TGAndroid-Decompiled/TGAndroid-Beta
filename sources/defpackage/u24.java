package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class u24 extends cg9 {
    public boolean h3;
    public final m54 i3;

    public u24(m54 m54Var, Context context) {
        super(context, null);
        this.i3 = m54Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        m54 m54Var = this.i3;
        if (!m54Var.f) {
            iz2 e = iz2.e();
            u24 u24Var = m54Var.E0;
            m54Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, u24Var, m54Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        m54 m54Var = this.i3;
        if (m54Var.J0 && m54Var.z0.b() > 0) {
            this.h3 = true;
            m54Var.F0.g1(0, 0);
            m54Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        m54Var.n(true);
    }

    @Override
    public final void p0(int i) {
        int i2;
        m54 m54Var = this.i3;
        h54 h54Var = m54Var.A0;
        if (m54Var.D0 != null) {
            z24 z24Var = m54Var.C0;
            if (m54Var.E0.canScrollVertically(-1)) {
                i2 = bm.h1();
            } else {
                i2 = 0;
            }
            z24Var.setUnderlineHeight(i2);
        }
        if (h54Var != null && getAdapter() == h54Var && h54Var.d == 0) {
            h54 h54Var2 = h54Var.P.x;
            if (!h54Var2.R.H0.G && !h54Var2.E) {
                if (m54Var.F0.M0() + 50 > h54Var.b()) {
                    g54 g54Var = h54Var.P;
                    Objects.requireNonNull(g54Var);
                    bm.f3(new t24(g54Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
