package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ju5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ku5 b;

    public ju5(ku5 ku5Var, byte b) {
        this.a = b;
        this.b = ku5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ku5 ku5Var = this.b;
        switch (b) {
            case 0:
                ku5Var.e.X1 = null;
                ku5Var.requestLayout();
                return;
            default:
                ku5Var.e.X1 = null;
                ku5Var.a = false;
                return;
        }
    }
}
