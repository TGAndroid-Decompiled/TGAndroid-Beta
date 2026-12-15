package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ge5 extends AnimatorListenerAdapter {
    public final sf5 a;

    public ge5(sf5 sf5Var) {
        this.a = sf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
