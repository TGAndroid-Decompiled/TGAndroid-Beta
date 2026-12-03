package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fb4 extends AnimatorListenerAdapter {
    public final hb4 a;

    public fb4(hb4 hb4Var) {
        this.a = hb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hb4 hb4Var = this.a;
        if (hb4Var.r) {
            hb4Var.d.setVisibility(4);
        } else {
            hb4Var.e.setVisibility(4);
        }
    }
}
