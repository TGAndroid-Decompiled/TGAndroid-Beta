package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class oy7 extends AnimatorListenerAdapter {
    public final byte a;
    public final az7 b;

    public oy7(az7 az7Var, byte b) {
        this.a = b;
        this.b = az7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        az7 az7Var = this.b;
        switch (b) {
            case 0:
                az7Var.L1 = 0.0f;
                az7Var.J1.setAlpha(1.0f);
                az7Var.J1.setVisibility(8);
                az7Var.J1.k();
                return;
            case 1:
                az7Var.d2.setTranslationY(0.0f);
                return;
            default:
                az7Var.g2 = false;
                az7Var.d2.setTranslationY(0.0f);
                az7Var.t0();
                return;
        }
    }
}
