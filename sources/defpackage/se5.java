package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class se5 extends AnimatorListenerAdapter {
    public final byte a;
    public final we5 b;

    public se5(we5 we5Var, byte b) {
        this.a = b;
        this.b = we5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        we5 we5Var = this.b;
        switch (b) {
            case 0:
                we5Var.b.setVisibility(8);
                we5Var.I = false;
                we5Var.J = 0.0f;
                return;
            default:
                we5Var.e.setVisibility(8);
                return;
        }
    }
}
