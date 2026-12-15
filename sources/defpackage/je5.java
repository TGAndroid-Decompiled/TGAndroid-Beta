package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class je5 extends AnimatorListenerAdapter {
    public final vf5 a;

    public je5(vf5 vf5Var) {
        this.a = vf5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
