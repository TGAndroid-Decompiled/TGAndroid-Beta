package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sx1 extends AnimatorListenerAdapter {
    public final pu7 a;

    public sx1(pu7 pu7Var) {
        this.a = pu7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.u(1.0f);
    }
}
