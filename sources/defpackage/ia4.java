package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ia4 extends AnimatorListenerAdapter {
    public final ka4 a;

    public ia4(ka4 ka4Var) {
        this.a = ka4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ka4 ka4Var = this.a;
        if (ka4Var.r) {
            ka4Var.d.setVisibility(4);
        } else {
            ka4Var.e.setVisibility(4);
        }
    }
}
