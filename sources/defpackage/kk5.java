package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kk5 extends AnimatorListenerAdapter {
    public final byte a;
    public final mk5 b;

    public kk5(mk5 mk5Var, byte b) {
        this.a = b;
        this.b = mk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mk5 mk5Var = this.b;
        switch (b) {
            case 0:
                if (mk5Var.f0 == animator) {
                    mk5Var.f0 = null;
                    mk5Var.b();
                    return;
                }
                return;
            default:
                if (mk5Var.e0 == animator) {
                    mk5Var.e0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                lk5 lk5Var = this.b.d0;
                if (lk5Var != null) {
                    ((kl8) lk5Var).a.i0.requestLayout();
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
