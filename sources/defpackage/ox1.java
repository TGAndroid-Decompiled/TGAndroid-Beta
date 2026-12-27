package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ox1 extends AnimatorListenerAdapter {
    public final zu7 a;

    public ox1(zu7 zu7Var) {
        this.a = zu7Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        this.a.u(1.0f);
    }
}
