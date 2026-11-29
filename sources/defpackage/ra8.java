package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ra8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ta8 b;

    public ra8(ta8 ta8Var, byte b) {
        this.a = b;
        this.b = ta8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ta8 ta8Var = this.b;
        switch (b) {
            case 0:
                ta8Var.s = null;
                return;
            default:
                ta8Var.w = null;
                return;
        }
    }
}
