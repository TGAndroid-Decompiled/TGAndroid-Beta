package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ug5 extends AnimatorListenerAdapter {
    public final byte a;
    public final wg5 b;

    public ug5(wg5 wg5Var, byte b) {
        this.a = b;
        this.b = wg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wg5 wg5Var = this.b;
        switch (b) {
            case 0:
                if (wg5Var.c0 == animator) {
                    wg5Var.c0 = null;
                    wg5Var.b();
                    return;
                }
                return;
            default:
                if (wg5Var.b0 == animator) {
                    wg5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                vg5 vg5Var = this.b.a0;
                if (vg5Var != null) {
                    ((uf8) vg5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
