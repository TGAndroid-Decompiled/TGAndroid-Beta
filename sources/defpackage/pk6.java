package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pk6 extends AnimatorListenerAdapter {
    public final byte a;
    public final nn6 b;

    public pk6(nn6 nn6Var, byte b) {
        this.a = b;
        this.b = nn6Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nn6 nn6Var = this.b;
        switch (b) {
            case 0:
                if (nn6Var.d == animator) {
                    nn6Var.d = null;
                    return;
                }
                return;
            default:
                nn6Var.c.setVisibility(8);
                if (nn6Var.d == animator) {
                    nn6Var.d = null;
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
