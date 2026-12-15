package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class op4 extends AnimatorListenerAdapter {
    public final byte a;
    public final tp4 b;

    public op4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                tp4Var.a.c(false, true);
                return;
            default:
                tp4Var.y = null;
                return;
        }
    }
}
