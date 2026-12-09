package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class if8 extends AnimatorListenerAdapter {
    public final byte a;
    public final lf8 b;

    public if8(lf8 lf8Var, byte b) {
        this.a = b;
        this.b = lf8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lf8 lf8Var = this.b;
        switch (b) {
            case 0:
                lf8Var.s1 = null;
                return;
            default:
                lf8Var.t1 = null;
                return;
        }
    }
}
