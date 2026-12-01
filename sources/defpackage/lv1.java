package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lv1 extends AnimatorListenerAdapter {
    public final sk7 a;

    public lv1(sk7 sk7Var) {
        this.a = sk7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.q(1.0f);
    }
}
