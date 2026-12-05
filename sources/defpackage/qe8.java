package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qe8 extends AnimatorListenerAdapter {
    public final byte a;
    public final se8 b;

    public qe8(se8 se8Var, byte b) {
        this.a = b;
        this.b = se8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        se8 se8Var = this.b;
        switch (b) {
            case 0:
                se8Var.s = null;
                return;
            default:
                se8Var.w = null;
                return;
        }
    }
}
