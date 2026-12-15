package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dw1 extends AnimatorListenerAdapter {
    public final yn7 a;

    public dw1(yn7 yn7Var) {
        this.a = yn7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.u(1.0f);
    }
}
