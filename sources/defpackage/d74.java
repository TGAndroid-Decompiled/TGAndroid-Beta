package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class d74 extends y3d {
    public final n94 A0;

    public d74(n94 n94Var, Context context) {
        super(context);
        this.A0 = n94Var;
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
        n94 n94Var = this.A0;
        t74 t74Var = n94Var.M;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        n94Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                n94Var.U0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(t74Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(k93.h);
                ofFloat.start();
                n94Var.E(1, 0);
                if (t74Var != null) {
                    t74Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                n94Var.l0.E0(0);
                return;
            } else {
                n94Var.H0.E0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
