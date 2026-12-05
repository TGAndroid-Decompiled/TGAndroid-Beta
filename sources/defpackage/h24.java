package defpackage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
public final class h24 extends vpc {
    public final s44 x0;

    public h24(s44 s44Var, Context context) {
        super(context);
        this.x0 = s44Var;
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
        s44 s44Var = this.x0;
        x24 x24Var = s44Var.J;
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        s44Var.R(z2);
        if (i == getCurrentItem()) {
            if (i == 0) {
                s44Var.R0[1] = 0;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(x24Var, ViewGroup.TRANSLATION_Y, 0.0f);
                ofFloat.setDuration(150L);
                ofFloat.setInterpolator(j63.h);
                ofFloat.start();
                s44Var.E(1, 0);
                if (x24Var != null) {
                    x24Var.j(0, true);
                    return;
                }
                return;
            } else if (i == 1) {
                s44Var.i0.C0(0);
                return;
            } else {
                s44Var.E0.C0(1);
                return;
            }
        }
        super.x(i, z);
    }
}
