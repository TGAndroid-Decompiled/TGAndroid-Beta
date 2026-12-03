package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sb5 extends AnimatorListenerAdapter {
    public final fd5 a;

    public sb5(fd5 fd5Var) {
        this.a = fd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
