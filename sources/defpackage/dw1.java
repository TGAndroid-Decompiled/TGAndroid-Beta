package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dw1 extends AnimatorListenerAdapter {
    public final ao7 a;

    public dw1(ao7 ao7Var) {
        this.a = ao7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.u(1.0f);
    }
}
