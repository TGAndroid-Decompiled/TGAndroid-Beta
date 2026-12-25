package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class do8 extends AnimatorListenerAdapter {
    public final byte a;
    public final fo8 b;

    public do8(fo8 fo8Var, byte b) {
        this.a = b;
        this.b = fo8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fo8 fo8Var = this.b;
        switch (b) {
            case 0:
                fo8Var.s = null;
                return;
            default:
                fo8Var.w = null;
                return;
        }
    }
}
