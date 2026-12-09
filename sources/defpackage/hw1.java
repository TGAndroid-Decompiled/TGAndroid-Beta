package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hw1 extends AnimatorListenerAdapter {
    public final kn7 a;

    public hw1(kn7 kn7Var) {
        this.a = kn7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.t(1.0f);
    }
}
