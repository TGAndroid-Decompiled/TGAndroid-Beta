package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class i14 extends hlc {
    public final t34 x0;

    public i14(t34 t34Var, Context context) {
        super(context);
        this.x0 = t34Var;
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
        t34 t34Var = this.x0;
        y14 y14Var = t34Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        t34Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                t34Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(y14Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(r53.h);
                ofFloat.start();
                t34Var.E(1, 0);
                if (y14Var != null) {
                    y14Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                t34Var.i0.A0(0);
                return;
            } else {
                t34Var.E0.A0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
