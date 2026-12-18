package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tl5 extends AnimatorListenerAdapter {
    public final byte a;
    public final yl5 b;

    public tl5(yl5 yl5Var, byte b) {
        this.a = b;
        this.b = yl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yl5 yl5Var = this.b;
        switch (b) {
            case 0:
                yl5Var.b.setVisibility(8);
                yl5Var.I = false;
                yl5Var.J = 0.0f;
                return;
            default:
                yl5Var.e.setVisibility(8);
                return;
        }
    }
}
