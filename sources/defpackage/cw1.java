package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cw1 extends AnimatorListenerAdapter {
    public final xn7 a;

    public cw1(xn7 xn7Var) {
        this.a = xn7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.u(1.0f);
    }
}
