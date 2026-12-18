package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ej5 extends AnimatorListenerAdapter {
    public final rk5 a;

    public ej5(rk5 rk5Var) {
        this.a = rk5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.P2 = null;
    }
}
