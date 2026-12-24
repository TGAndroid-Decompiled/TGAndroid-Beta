package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class an9 extends AnimatorListenerAdapter {
    public final zm9 a;
    public final bn9 b;

    public an9(bn9 bn9Var, zm9 zm9Var) {
        this.b = bn9Var;
        this.a = zm9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zm9 zm9Var = this.a;
        zm9Var.setLayerType(0, null);
        this.b.d.removeView(zm9Var);
    }
}
