package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sz5 extends AnimatorListenerAdapter {
    public final byte a;
    public final tz5 b;

    public sz5(tz5 tz5Var, byte b) {
        this.a = b;
        this.b = tz5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tz5 tz5Var = this.b;
        switch (b) {
            case 0:
                tz5Var.e.T1 = null;
                tz5Var.requestLayout();
                return;
            default:
                tz5Var.e.T1 = null;
                tz5Var.a = false;
                return;
        }
    }
}
