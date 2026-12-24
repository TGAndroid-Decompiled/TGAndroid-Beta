package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ac4 extends AnimatorListenerAdapter {
    public final cc4 a;

    public ac4(cc4 cc4Var) {
        this.a = cc4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        cc4 cc4Var = this.a;
        if (cc4Var.r) {
            cc4Var.d.setVisibility(4);
        } else {
            cc4Var.e.setVisibility(4);
        }
    }
}
