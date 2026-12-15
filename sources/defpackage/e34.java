package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class e34 extends psc {
    public final p54 x0;

    public e34(p54 p54Var, Context context) {
        super(context);
        this.x0 = p54Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.x0.f) {
            return false;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(canScrollHorizontally(-1));
        }
        try {
            return super.onInterceptTouchEvent(motionEvent);
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    @Override
    public final void x(int i, boolean z) {
        boolean z2;
        p54 p54Var = this.x0;
        u34 u34Var = p54Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        p54Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                p54Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(u34Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                p54Var.F(1, 0);
                if (u34Var != null) {
                    u34Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                p54Var.i0.D0(0);
                return;
            } else {
                p54Var.E0.D0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
