package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ds6 extends AnimatorListenerAdapter {
    public final byte a;
    public final ev6 b;

    public ds6(ev6 ev6Var, byte b) {
        this.a = b;
        this.b = ev6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ev6 ev6Var = this.b;
        switch (b) {
            case 0:
                if (ev6Var.d == animator) {
                    ev6Var.d = null;
                    return;
                }
                return;
            default:
                ev6Var.c.setVisibility(8);
                if (ev6Var.d == animator) {
                    ev6Var.d = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.c.setVisibility(0);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
