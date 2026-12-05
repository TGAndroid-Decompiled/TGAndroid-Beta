package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ac5 extends AnimatorListenerAdapter {
    public final nd5 a;

    public ac5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
