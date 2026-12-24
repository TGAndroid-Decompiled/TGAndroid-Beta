package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ux1 extends AnimatorListenerAdapter {
    public final dv7 a;

    public ux1(dv7 dv7Var) {
        this.a = dv7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.u(1.0f);
    }
}
