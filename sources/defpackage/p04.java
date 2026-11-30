package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class p04 extends emc {
    public final a34 x0;

    public p04(a34 a34Var, Context context) {
        super(context);
        this.x0 = a34Var;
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
        a34 a34Var = this.x0;
        f14 f14Var = a34Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        a34Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                a34Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f14Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(v43.h);
                ofFloat.start();
                a34Var.E(1, 0);
                if (f14Var != null) {
                    f14Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                a34Var.i0.B0(0);
                return;
            } else {
                a34Var.E0.B0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
