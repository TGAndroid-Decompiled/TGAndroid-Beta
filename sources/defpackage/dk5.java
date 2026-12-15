package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fk5 b;

    public dk5(fk5 fk5Var, byte b) {
        this.a = b;
        this.b = fk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fk5 fk5Var = this.b;
        switch (b) {
            case 0:
                if (fk5Var.c0 == animator) {
                    fk5Var.c0 = null;
                    fk5Var.b();
                    return;
                }
                return;
            default:
                if (fk5Var.b0 == animator) {
                    fk5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                ek5 ek5Var = this.b.a0;
                if (ek5Var != null) {
                    ((zj8) ek5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
