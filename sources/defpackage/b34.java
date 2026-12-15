package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class b34 extends fsc {
    public final m54 x0;

    public b34(m54 m54Var, Context context) {
        super(context);
        this.x0 = m54Var;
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
        m54 m54Var = this.x0;
        r34 r34Var = m54Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        m54Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                m54Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(r34Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(f73.h);
                ofFloat.start();
                m54Var.E(1, 0);
                if (r34Var != null) {
                    r34Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                m54Var.i0.D0(0);
                return;
            } else {
                m54Var.E0.D0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
