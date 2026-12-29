package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ph8 extends AnimatorListenerAdapter {
    public final byte a;
    public final rh8 b;

    public ph8(rh8 rh8Var, byte b) {
        this.a = b;
        this.b = rh8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rh8 rh8Var = this.b;
        switch (b) {
            case 0:
                rh8Var.v1 = null;
                return;
            default:
                rh8Var.w1 = null;
                return;
        }
    }
}
