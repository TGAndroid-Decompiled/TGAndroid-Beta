package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class f04 extends n99 {
    public boolean g3;
    public final x24 h3;

    public f04(x24 x24Var, Context context) {
        super(context, null);
        this.h3 = x24Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.h3.n2.g();
    }

    @Override
    public final void o0(int i) {
        int i2;
        x24 x24Var = this.h3;
        s24 s24Var = x24Var.A0;
        if (x24Var.D0 != null) {
            k04 k04Var = x24Var.C0;
            if (x24Var.E0.canScrollVertically(-1)) {
                i2 = gl.f1();
            } else {
                i2 = 0;
            }
            k04Var.setUnderlineHeight(i2);
        }
        if (s24Var != null && getAdapter() == s24Var && s24Var.d == 0) {
            s24 s24Var2 = s24Var.P.x;
            if (!s24Var2.R.H0.G && !s24Var2.E) {
                if (x24Var.F0.M0() + 50 > s24Var.b()) {
                    r24 r24Var = s24Var.P;
                    Objects.requireNonNull(r24Var);
                    gl.d3(new e04(r24Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x24 x24Var = this.h3;
        if (!x24Var.f) {
            ax2 e = ax2.e();
            f04 f04Var = x24Var.E0;
            x24Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, f04Var, x24Var.h2, this.o2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        x24 x24Var = this.h3;
        if (x24Var.J0 && x24Var.z0.b() > 0) {
            this.g3 = true;
            x24Var.F0.g1(0, 0);
            x24Var.J0 = false;
            this.g3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        x24Var.n(true);
    }

    @Override
    public final void requestLayout() {
        if (this.g3) {
            return;
        }
        super.requestLayout();
    }
}
