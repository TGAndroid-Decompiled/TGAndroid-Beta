package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ug4 extends AnimatorListenerAdapter {
    public final wg4 a;

    public ug4(wg4 wg4Var) {
        this.a = wg4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        wg4 wg4Var = this.a;
        if (wg4Var.r) {
            wg4Var.d.setVisibility(4);
        } else {
            wg4Var.e.setVisibility(4);
        }
    }
}
