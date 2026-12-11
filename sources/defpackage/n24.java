package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class n24 extends mqc {
    public final y44 x0;

    public n24(y44 y44Var, Context context) {
        super(context);
        this.x0 = y44Var;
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
        y44 y44Var = this.x0;
        d34 d34Var = y44Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        y44Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                y44Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(d34Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(r63.h);
                ofFloat.start();
                y44Var.E(1, 0);
                if (d34Var != null) {
                    d34Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                y44Var.i0.C0(0);
                return;
            } else {
                y44Var.E0.C0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
