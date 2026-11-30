package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class m04 extends wkc {
    public final x24 x0;

    public m04(x24 x24Var, Context context) {
        super(context);
        this.x0 = x24Var;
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
        x24 x24Var = this.x0;
        c14 c14Var = x24Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        x24Var.Q(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                x24Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(c14Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(t43.h);
                ofFloat.start();
                x24Var.E(1, 0);
                if (c14Var != null) {
                    c14Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                x24Var.i0.B0(0);
                return;
            } else {
                x24Var.E0.B0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
