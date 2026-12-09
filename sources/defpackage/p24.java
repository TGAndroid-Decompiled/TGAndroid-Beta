package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class p24 extends wqc {
    public final a54 x0;

    public p24(a54 a54Var, Context context) {
        super(context);
        this.x0 = a54Var;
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
        a54 a54Var = this.x0;
        f34 f34Var = a54Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        a54Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                a54Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(f34Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(t63.h);
                ofFloat.start();
                a54Var.F(1, 0);
                if (f34Var != null) {
                    f34Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                a54Var.i0.C0(0);
                return;
            } else {
                a54Var.E0.C0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
