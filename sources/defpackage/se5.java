package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class se5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ue5 b;

    public se5(ue5 ue5Var, byte b) {
        this.a = b;
        this.b = ue5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ue5 ue5Var = this.b;
        switch (b) {
            case 0:
                if (ue5Var.c0 == animator) {
                    ue5Var.c0 = null;
                    ue5Var.b();
                    return;
                }
                return;
            default:
                if (ue5Var.b0 == animator) {
                    ue5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                te5 te5Var = this.b.a0;
                if (te5Var != null) {
                    ((id8) te5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
