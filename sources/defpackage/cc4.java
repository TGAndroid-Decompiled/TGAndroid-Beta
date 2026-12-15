package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cc4 extends AnimatorListenerAdapter {
    public final ec4 a;

    public cc4(ec4 ec4Var) {
        this.a = ec4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ec4 ec4Var = this.a;
        if (ec4Var.r) {
            ec4Var.d.setVisibility(4);
        } else {
            ec4Var.e.setVisibility(4);
        }
    }
}
