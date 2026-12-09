package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ld5 extends AnimatorListenerAdapter {
    public final xe5 a;

    public ld5(xe5 xe5Var) {
        this.a = xe5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
