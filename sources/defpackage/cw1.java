package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cw1 extends AnimatorListenerAdapter {
    public final em7 a;

    public cw1(em7 em7Var) {
        this.a = em7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.t(1.0f);
    }
}
