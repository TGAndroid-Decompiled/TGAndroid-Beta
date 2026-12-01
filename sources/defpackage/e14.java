package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class e14 extends xb9 {
    public boolean g3;
    public final w34 h3;

    public e14(w34 w34Var, Context context) {
        super(context, null);
        this.h3 = w34Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        w34 w34Var = this.h3;
        r34 r34Var = w34Var.A0;
        if (w34Var.D0 != null) {
            j14 j14Var = w34Var.C0;
            if (w34Var.E0.canScrollVertically(-1)) {
                i2 = gl.f1();
            } else {
                i2 = 0;
            }
            j14Var.setUnderlineHeight(i2);
        }
        if (r34Var != null && getAdapter() == r34Var && r34Var.d == 0) {
            r34 r34Var2 = r34Var.P.x;
            if (!r34Var2.R.H0.G && !r34Var2.E) {
                if (w34Var.F0.M0() + 50 > r34Var.b()) {
                    q34 q34Var = r34Var.P;
                    Objects.requireNonNull(q34Var);
                    gl.d3(new d14(q34Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w34 w34Var = this.h3;
        if (!w34Var.f) {
            vx2 e = vx2.e();
            e14 e14Var = w34Var.E0;
            w34Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, e14Var, w34Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w34 w34Var = this.h3;
        if (w34Var.J0 && w34Var.z0.b() > 0) {
            this.g3 = true;
            w34Var.F0.g1(0, 0);
            w34Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        w34Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
