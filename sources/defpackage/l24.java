package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class l24 extends cqc {
    public final w44 x0;

    public l24(w44 w44Var, Context context) {
        super(context);
        this.x0 = w44Var;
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
        w44 w44Var = this.x0;
        b34 b34Var = w44Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        w44Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                w44Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b34Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(n63.h);
                ofFloat.start();
                w44Var.E(1, 0);
                if (b34Var != null) {
                    b34Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                w44Var.i0.C0(0);
                return;
            } else {
                w44Var.E0.C0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
