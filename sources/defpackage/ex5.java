package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ex5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fx5 b;

    public ex5(fx5 fx5Var, byte b) {
        this.a = b;
        this.b = fx5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fx5 fx5Var = this.b;
        switch (b) {
            case 0:
                fx5Var.e.T1 = null;
                fx5Var.requestLayout();
                return;
            default:
                fx5Var.e.T1 = null;
                fx5Var.a = false;
                return;
        }
    }
}
