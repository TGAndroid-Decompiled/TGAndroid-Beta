package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class km8 extends AnimatorListenerAdapter {
    public final byte a;
    public final lm8 b;

    public km8(lm8 lm8Var, byte b) {
        this.a = b;
        this.b = lm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lm8 lm8Var = this.b;
        switch (b) {
            case 0:
                lm8Var.a.n.setVisibility(8);
                return;
            default:
                lm8Var.a.h.setVisibility(8);
                return;
        }
    }
}
