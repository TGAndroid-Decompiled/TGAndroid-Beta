package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dc4 extends AnimatorListenerAdapter {
    public final fc4 a;

    public dc4(fc4 fc4Var) {
        this.a = fc4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fc4 fc4Var = this.a;
        if (fc4Var.r) {
            fc4Var.d.setVisibility(4);
        } else {
            fc4Var.e.setVisibility(4);
        }
    }
}
