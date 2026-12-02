package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ui6 extends AnimatorListenerAdapter {
    public final byte a;
    public final sl6 b;

    public ui6(sl6 sl6Var, byte b) {
        this.a = b;
        this.b = sl6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sl6 sl6Var = this.b;
        switch (b) {
            case 0:
                if (sl6Var.d == animator) {
                    sl6Var.d = null;
                    return;
                }
                return;
            default:
                sl6Var.c.setVisibility(8);
                if (sl6Var.d == animator) {
                    sl6Var.d = null;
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
