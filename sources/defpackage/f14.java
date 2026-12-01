package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class f14 extends wb9 {
    public boolean g3;
    public final x34 h3;

    public f14(x34 x34Var, Context context) {
        super(context, null);
        this.h3 = x34Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        x34 x34Var = this.h3;
        s34 s34Var = x34Var.A0;
        if (x34Var.D0 != null) {
            k14 k14Var = x34Var.C0;
            if (x34Var.E0.canScrollVertically(-1)) {
                i2 = gl.f1();
            } else {
                i2 = 0;
            }
            k14Var.setUnderlineHeight(i2);
        }
        if (s34Var != null && getAdapter() == s34Var && s34Var.d == 0) {
            s34 s34Var2 = s34Var.P.x;
            if (!s34Var2.R.H0.G && !s34Var2.E) {
                if (x34Var.F0.M0() + 50 > s34Var.b()) {
                    r34 r34Var = s34Var.P;
                    Objects.requireNonNull(r34Var);
                    gl.d3(new e14(r34Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x34 x34Var = this.h3;
        if (!x34Var.f) {
            vx2 e = vx2.e();
            f14 f14Var = x34Var.E0;
            x34Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, f14Var, x34Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x34 x34Var = this.h3;
        if (x34Var.J0 && x34Var.z0.b() > 0) {
            this.g3 = true;
            x34Var.F0.g1(0, 0);
            x34Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x34Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
