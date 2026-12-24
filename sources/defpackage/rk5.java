package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final tk5 b;

    public rk5(tk5 tk5Var, byte b) {
        this.a = b;
        this.b = tk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tk5 tk5Var = this.b;
        switch (b) {
            case 0:
                if (tk5Var.c0 == animator) {
                    tk5Var.c0 = null;
                    tk5Var.b();
                    return;
                }
                return;
            default:
                if (tk5Var.b0 == animator) {
                    tk5Var.b0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                sk5 sk5Var = this.b.a0;
                if (sk5Var != null) {
                    ((sl8) sk5Var).a.f0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
