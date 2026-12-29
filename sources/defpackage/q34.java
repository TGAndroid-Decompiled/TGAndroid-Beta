package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class q34 extends ajf {
    public final u54 A0;

    public q34(u54 u54Var, Context context) {
        super(context);
        this.A0 = u54Var;
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.A0.f) {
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
        u54 u54Var = this.A0;
        b44 b44Var = u54Var.M;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        u54Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                u54Var.U0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(b44Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(i63.h);
                ofFloat.start();
                u54Var.D(1, 0);
                if (b44Var != null) {
                    b44Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                u54Var.l0.E0(0);
                return;
            } else {
                u54Var.H0.E0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
