package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tx5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ux5 b;

    public tx5(ux5 ux5Var, byte b) {
        this.a = b;
        this.b = ux5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ux5 ux5Var = this.b;
        switch (b) {
            case 0:
                ux5Var.e.T1 = null;
                ux5Var.requestLayout();
                return;
            default:
                ux5Var.e.T1 = null;
                ux5Var.a = false;
                return;
        }
    }
}
