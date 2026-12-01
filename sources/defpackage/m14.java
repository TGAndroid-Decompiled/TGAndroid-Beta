package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class m14 extends hnc {
    public final x34 x0;

    public m14(x34 x34Var, Context context) {
        super(context);
        this.x0 = x34Var;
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
        x34 x34Var = this.x0;
        c24 c24Var = x34Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        x34Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                x34Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c24Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(q53.h);
                ofFloat.start();
                x34Var.F(1, 0);
                if (c24Var != null) {
                    c24Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                x34Var.i0.C0(0);
                return;
            } else {
                x34Var.E0.C0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
