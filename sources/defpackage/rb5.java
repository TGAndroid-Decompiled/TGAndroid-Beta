package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class rb5 extends AnimatorListenerAdapter {
    public final ed5 a;

    public rb5(ed5 ed5Var) {
        this.a = ed5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
