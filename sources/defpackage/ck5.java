package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ck5 extends AnimatorListenerAdapter {
    public final pl5 a;

    public ck5(pl5 pl5Var) {
        this.a = pl5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.P2 = null;
    }
}
