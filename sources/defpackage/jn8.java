package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jn8 extends AnimatorListenerAdapter {
    public final byte a;
    public final mn8 b;

    public jn8(mn8 mn8Var, byte b) {
        this.a = b;
        this.b = mn8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mn8 mn8Var = this.b;
        switch (b) {
            case 0:
                mn8Var.v1 = null;
                return;
            default:
                mn8Var.w1 = null;
                return;
        }
    }
}
