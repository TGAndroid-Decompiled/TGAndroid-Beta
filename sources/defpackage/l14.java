package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class l14 extends lnc {
    public final w34 x0;

    public l14(w34 w34Var, Context context) {
        super(context);
        this.x0 = w34Var;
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
        w34 w34Var = this.x0;
        b24 b24Var = w34Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        w34Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                w34Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b24Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(q53.h);
                ofFloat.start();
                w34Var.F(1, 0);
                if (b24Var != null) {
                    b24Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                w34Var.i0.C0(0);
                return;
            } else {
                w34Var.E0.C0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
