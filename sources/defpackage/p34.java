package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class p34 extends dff {
    public final t54 A0;

    public p34(t54 t54Var, Context context) {
        super(context);
        this.A0 = t54Var;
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
        t54 t54Var = this.A0;
        a44 a44Var = t54Var.M;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        t54Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                t54Var.U0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(a44Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(h63.h);
                ofFloat.start();
                t54Var.D(1, 0);
                if (a44Var != null) {
                    a44Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                t54Var.l0.E0(0);
                return;
            } else {
                t54Var.H0.E0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
