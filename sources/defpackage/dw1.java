package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dw1 extends AnimatorListenerAdapter {
    public final xm7 a;

    public dw1(xm7 xm7Var) {
        this.a = xm7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.t(1.0f);
    }
}
