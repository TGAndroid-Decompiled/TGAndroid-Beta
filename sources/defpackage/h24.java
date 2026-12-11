package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class h24 extends af9 {
    public boolean h3;
    public final y44 i3;

    public h24(y44 y44Var, Context context) {
        super(context, null);
        this.i3 = y44Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        y44 y44Var = this.i3;
        t44 t44Var = y44Var.A0;
        if (y44Var.D0 != null) {
            l24 l24Var = y44Var.C0;
            if (y44Var.E0.canScrollVertically(-1)) {
                i2 = am.h1();
            } else {
                i2 = 0;
            }
            l24Var.setUnderlineHeight(i2);
        }
        if (t44Var != null && getAdapter() == t44Var && t44Var.d == 0) {
            t44 t44Var2 = t44Var.P.x;
            if (!t44Var2.R.H0.G && !t44Var2.E) {
                if (y44Var.F0.M0() + 50 > t44Var.b()) {
                    s44 s44Var = t44Var.P;
                    Objects.requireNonNull(s44Var);
                    am.f3(new g24(s44Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y44 y44Var = this.i3;
        if (!y44Var.f) {
            vy2 e = vy2.e();
            h24 h24Var = y44Var.E0;
            y44Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, h24Var, y44Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        y44 y44Var = this.i3;
        if (y44Var.J0 && y44Var.z0.b() > 0) {
            this.h3 = true;
            y44Var.F0.g1(0, 0);
            y44Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        y44Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
