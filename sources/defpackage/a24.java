package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class a24 extends pc9 {
    public boolean g3;
    public final s44 h3;

    public a24(s44 s44Var, Context context) {
        super(context, null);
        this.h3 = s44Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        s44 s44Var = this.h3;
        n44 n44Var = s44Var.A0;
        if (s44Var.D0 != null) {
            f24 f24Var = s44Var.C0;
            if (s44Var.E0.canScrollVertically(-1)) {
                i2 = pl.g1();
            } else {
                i2 = 0;
            }
            f24Var.setUnderlineHeight(i2);
        }
        if (n44Var != null && getAdapter() == n44Var && n44Var.d == 0) {
            n44 n44Var2 = n44Var.P.x;
            if (!n44Var2.R.H0.G && !n44Var2.E) {
                if (s44Var.F0.M0() + 50 > n44Var.b()) {
                    m44 m44Var = n44Var.P;
                    Objects.requireNonNull(m44Var);
                    pl.e3(new z14(m44Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s44 s44Var = this.h3;
        if (!s44Var.f) {
            py2 e = py2.e();
            a24 a24Var = s44Var.E0;
            s44Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, a24Var, s44Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        s44 s44Var = this.h3;
        if (s44Var.J0 && s44Var.z0.b() > 0) {
            this.g3 = true;
            s44Var.F0.g1(0, 0);
            s44Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        s44Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
