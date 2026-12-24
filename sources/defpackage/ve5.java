package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ve5 extends AnimatorListenerAdapter {
    public final jg5 a;

    public ve5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
