package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class e24 extends ee9 {
    public boolean h3;
    public final w44 i3;

    public e24(w44 w44Var, Context context) {
        super(context, null);
        this.i3 = w44Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        w44 w44Var = this.i3;
        r44 r44Var = w44Var.A0;
        if (w44Var.D0 != null) {
            j24 j24Var = w44Var.C0;
            if (w44Var.E0.canScrollVertically(-1)) {
                i2 = ul.g1();
            } else {
                i2 = 0;
            }
            j24Var.setUnderlineHeight(i2);
        }
        if (r44Var != null && getAdapter() == r44Var && r44Var.d == 0) {
            r44 r44Var2 = r44Var.P.x;
            if (!r44Var2.R.H0.G && !r44Var2.E) {
                if (w44Var.F0.M0() + 50 > r44Var.b()) {
                    q44 q44Var = r44Var.P;
                    Objects.requireNonNull(q44Var);
                    ul.e3(new d24(q44Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w44 w44Var = this.i3;
        if (!w44Var.f) {
            ty2 e = ty2.e();
            e24 e24Var = w44Var.E0;
            w44Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, e24Var, w44Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        w44 w44Var = this.i3;
        if (w44Var.J0 && w44Var.z0.b() > 0) {
            this.h3 = true;
            w44Var.F0.g1(0, 0);
            w44Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        w44Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
