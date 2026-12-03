package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qb5 extends AnimatorListenerAdapter {
    public final dd5 a;

    public qb5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
