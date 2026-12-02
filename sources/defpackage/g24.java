package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class g24 extends goc {
    public final r44 x0;

    public g24(r44 r44Var, Context context) {
        super(context);
        this.x0 = r44Var;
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
        r44 r44Var = this.x0;
        w24 w24Var = r44Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        r44Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                r44Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(w24Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                r44Var.E(1, 0);
                if (w24Var != null) {
                    w24Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                r44Var.i0.C0(0);
                return;
            } else {
                r44Var.E0.C0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
