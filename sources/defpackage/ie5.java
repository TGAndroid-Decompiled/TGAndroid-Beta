package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ie5 extends AnimatorListenerAdapter {
    public final uf5 a;

    public ie5(uf5 uf5Var) {
        this.a = uf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
