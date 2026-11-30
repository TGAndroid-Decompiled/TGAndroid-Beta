package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ta8 extends AnimatorListenerAdapter {
    public final byte a;
    public final wa8 b;

    public ta8(wa8 wa8Var, byte b) {
        this.a = b;
        this.b = wa8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wa8 wa8Var = this.b;
        switch (b) {
            case 0:
                wa8Var.w1 = null;
                return;
            default:
                wa8Var.x1 = null;
                return;
        }
    }
}
