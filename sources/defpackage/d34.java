package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class d34 extends yvc {
    public final n54 x0;

    public d34(n54 n54Var, Context context) {
        super(context);
        this.x0 = n54Var;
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
        n54 n54Var = this.x0;
        t34 t34Var = n54Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        n54Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                n54Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t34Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(a73.h);
                ofFloat.start();
                n54Var.E(1, 0);
                if (t34Var != null) {
                    t34Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                n54Var.i0.E0(0);
                return;
            } else {
                n54Var.E0.E0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
