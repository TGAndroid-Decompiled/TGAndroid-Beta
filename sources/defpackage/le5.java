package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class le5 extends AnimatorListenerAdapter {
    public final xf5 a;

    public le5(xf5 xf5Var) {
        this.a = xf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
