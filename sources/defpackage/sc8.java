package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sc8 extends AnimatorListenerAdapter {
    public final byte a;
    public final uc8 b;

    public sc8(uc8 uc8Var, byte b) {
        this.a = b;
        this.b = uc8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uc8 uc8Var = this.b;
        switch (b) {
            case 0:
                uc8Var.s = null;
                return;
            default:
                uc8Var.w = null;
                return;
        }
    }
}
