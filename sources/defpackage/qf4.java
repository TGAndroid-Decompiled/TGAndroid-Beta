package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qf4 extends AnimatorListenerAdapter {
    public final sf4 a;

    public qf4(sf4 sf4Var) {
        this.a = sf4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        sf4 sf4Var = this.a;
        if (sf4Var.r) {
            sf4Var.d.setVisibility(4);
        } else {
            sf4Var.e.setVisibility(4);
        }
    }
}
