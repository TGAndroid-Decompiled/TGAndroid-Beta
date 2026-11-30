package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class i04 extends ta9 {
    public boolean g3;
    public final a34 h3;

    public i04(a34 a34Var, Context context) {
        super(context, null);
        this.h3 = a34Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        a34 a34Var = this.h3;
        v24 v24Var = a34Var.A0;
        if (a34Var.D0 != null) {
            n04 n04Var = a34Var.C0;
            if (a34Var.E0.canScrollVertically(-1)) {
                i2 = hl.f1();
            } else {
                i2 = 0;
            }
            n04Var.setUnderlineHeight(i2);
        }
        if (v24Var != null && getAdapter() == v24Var && v24Var.d == 0) {
            v24 v24Var2 = v24Var.P.x;
            if (!v24Var2.R.H0.G && !v24Var2.E) {
                if (a34Var.F0.M0() + 50 > v24Var.b()) {
                    u24 u24Var = v24Var.P;
                    Objects.requireNonNull(u24Var);
                    hl.d3(new h04(u24Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a34 a34Var = this.h3;
        if (!a34Var.f) {
            cx2 e = cx2.e();
            i04 i04Var = a34Var.E0;
            a34Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, i04Var, a34Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a34 a34Var = this.h3;
        if (a34Var.J0 && a34Var.z0.b() > 0) {
            this.g3 = true;
            a34Var.F0.g1(0, 0);
            a34Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        a34Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
