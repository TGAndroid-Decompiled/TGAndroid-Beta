package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class j24 extends jf9 {
    public boolean h3;
    public final a54 i3;

    public j24(a54 a54Var, Context context) {
        super(context, null);
        this.i3 = a54Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.i3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        a54 a54Var = this.i3;
        v44 v44Var = a54Var.A0;
        if (a54Var.D0 != null) {
            n24 n24Var = a54Var.C0;
            if (a54Var.E0.canScrollVertically(-1)) {
                i2 = bm.h1();
            } else {
                i2 = 0;
            }
            n24Var.setUnderlineHeight(i2);
        }
        if (v44Var != null && getAdapter() == v44Var && v44Var.d == 0) {
            v44 v44Var2 = v44Var.P.x;
            if (!v44Var2.R.H0.G && !v44Var2.E) {
                if (a54Var.F0.M0() + 50 > v44Var.b()) {
                    u44 u44Var = v44Var.P;
                    Objects.requireNonNull(u44Var);
                    bm.f3(new i24(u44Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a54 a54Var = this.i3;
        if (!a54Var.f) {
            yy2 e = yy2.e();
            j24 j24Var = a54Var.E0;
            a54Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, j24Var, a54Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a54 a54Var = this.i3;
        if (a54Var.J0 && a54Var.z0.b() > 0) {
            this.h3 = true;
            a54Var.F0.g1(0, 0);
            a54Var.J0 = false;
            this.h3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        a54Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.h3) {
            return;
        }
        super.requestLayout();
    }
}
