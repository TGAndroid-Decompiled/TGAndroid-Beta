package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class f74 extends j5d {
    public final p94 A0;

    public f74(p94 p94Var, Context context) {
        super(context);
        this.A0 = p94Var;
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
        p94 p94Var = this.A0;
        v74 v74Var = p94Var.M;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        p94Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                p94Var.U0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v74Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(m93.h);
                ofFloat.start();
                p94Var.E(1, 0);
                if (v74Var != null) {
                    v74Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                p94Var.l0.E0(0);
                return;
            } else {
                p94Var.H0.E0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
