package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lk5 extends AnimatorListenerAdapter {
    public final yl5 a;

    public lk5(yl5 yl5Var) {
        this.a = yl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.P2 = null;
    }
}
