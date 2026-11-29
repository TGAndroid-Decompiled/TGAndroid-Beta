package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class b14 extends w99 {
    public boolean g3;
    public final t34 h3;

    public b14(t34 t34Var, Context context) {
        super(context, null);
        this.h3 = t34Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override
    public final void n0(int i) {
        int i2;
        t34 t34Var = this.h3;
        o34 o34Var = t34Var.A0;
        if (t34Var.D0 != null) {
            g14 g14Var = t34Var.C0;
            if (t34Var.E0.canScrollVertically(-1)) {
                i2 = hm.e1();
            } else {
                i2 = 0;
            }
            g14Var.setUnderlineHeight(i2);
        }
        if (o34Var != null && getAdapter() == o34Var && o34Var.d == 0) {
            o34 o34Var2 = o34Var.P.x;
            if (!o34Var2.R.H0.G && !o34Var2.E) {
                if (t34Var.F0.M0() + 50 > o34Var.b()) {
                    n34 n34Var = o34Var.P;
                    Objects.requireNonNull(n34Var);
                    hm.c3(new a14(n34Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t34 t34Var = this.h3;
        if (!t34Var.f) {
            xx2 e = xx2.e();
            b14 b14Var = t34Var.E0;
            t34Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, b14Var, t34Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        t34 t34Var = this.h3;
        if (t34Var.J0 && t34Var.z0.b() > 0) {
            this.g3 = true;
            t34Var.F0.g1(0, 0);
            t34Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        t34Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
