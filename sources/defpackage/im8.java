package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class im8 extends AnimatorListenerAdapter {
    public final byte a;
    public final jm8 b;

    public im8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                jm8Var.a.n.setVisibility(8);
                return;
            default:
                jm8Var.a.h.setVisibility(8);
                return;
        }
    }
}
