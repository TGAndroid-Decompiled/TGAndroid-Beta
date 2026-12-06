package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gc5 extends AnimatorListenerAdapter {
    public final td5 a;

    public gc5(td5 td5Var) {
        this.a = td5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        this.a.M2 = null;
    }
}
