package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class d34 extends nsc {
    public final o54 x0;

    public d34(o54 o54Var, Context context) {
        super(context);
        this.x0 = o54Var;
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
        o54 o54Var = this.x0;
        t34 t34Var = o54Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        o54Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                o54Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t34Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                o54Var.F(1, 0);
                if (t34Var != null) {
                    t34Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                o54Var.i0.D0(0);
                return;
            } else {
                o54Var.E0.D0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
