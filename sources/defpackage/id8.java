package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class id8 extends AnimatorListenerAdapter {
    public final byte a;
    public final kd8 b;

    public id8(kd8 kd8Var, byte b) {
        this.a = b;
        this.b = kd8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kd8 kd8Var = this.b;
        switch (b) {
            case 0:
                kd8Var.s = null;
                return;
            default:
                kd8Var.w = null;
                return;
        }
    }
}
