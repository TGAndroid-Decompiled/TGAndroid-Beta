package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ox5 extends AnimatorListenerAdapter {
    public final byte a;
    public final px5 b;

    public ox5(px5 px5Var, byte b) {
        this.a = b;
        this.b = px5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        px5 px5Var = this.b;
        switch (b) {
            case 0:
                px5Var.e.T1 = null;
                px5Var.requestLayout();
                return;
            default:
                px5Var.e.T1 = null;
                px5Var.a = false;
                return;
        }
    }
}
