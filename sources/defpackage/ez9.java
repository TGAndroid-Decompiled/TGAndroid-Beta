package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ez9 extends AnimatorListenerAdapter {
    public final byte a;
    public final kz9 b;

    public ez9(kz9 kz9Var, byte b) {
        this.a = b;
        this.b = kz9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kz9 kz9Var = this.b;
        switch (b) {
            case 0:
                kz9Var.b0 = null;
                return;
            case 1:
                kz9Var.Y = null;
                return;
            default:
                kz9Var.s0 = null;
                return;
        }
    }
}
