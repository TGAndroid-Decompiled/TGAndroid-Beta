package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gb4 extends AnimatorListenerAdapter {
    public final ib4 a;

    public gb4(ib4 ib4Var) {
        this.a = ib4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ib4 ib4Var = this.a;
        if (ib4Var.r) {
            ib4Var.d.setVisibility(4);
        } else {
            ib4Var.e.setVisibility(4);
        }
    }
}
