package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import j$.util.Objects;
public final class s54 extends dn9 {
    public boolean k3;
    public final i84 l3;

    public s54(i84 i84Var, Context context) {
        super(context, null);
        this.l3 = i84Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.l3.p2.g();
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i84 i84Var = this.l3;
        if (!i84Var.f) {
            n03 e = n03.e();
            s54 s54Var = i84Var.H0;
            i84Var.getMeasuredHeight();
            boolean h = e.h(motionEvent, s54Var, i84Var.j2, this.r2);
            if (!super.onInterceptTouchEvent(motionEvent) && !h) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        i84 i84Var = this.l3;
        if (i84Var.M0 && i84Var.C0.b() > 0) {
            this.k3 = true;
            i84Var.I0.g1(0, 0);
            i84Var.M0 = false;
            this.k3 = false;
        }
        super.onLayout(z, i, i2, i3, i4);
        i84Var.n(true);
    }

    @Override
    public final void q0(int i) {
        int i2;
        i84 i84Var = this.l3;
        d84 d84Var = i84Var.D0;
        if (i84Var.G0 != null) {
            w54 w54Var = i84Var.F0;
            if (i84Var.H0.canScrollVertically(-1)) {
                i2 = cm.h1();
            } else {
                i2 = 0;
            }
            w54Var.setUnderlineHeight(i2);
        }
        if (d84Var != null && getAdapter() == d84Var && d84Var.d == 0 && !d84Var.S.a() && !d84Var.S.x.H) {
            if (i84Var.I0.M0() + 50 > d84Var.b()) {
                c84 c84Var = d84Var.S;
                Objects.requireNonNull(c84Var);
                cm.f3(new r54(c84Var, (byte) 0));
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.k3) {
            return;
        }
        super.requestLayout();
    }
}
