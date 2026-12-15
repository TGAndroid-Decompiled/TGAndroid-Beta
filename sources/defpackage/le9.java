package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class le9 extends AnimatorListenerAdapter {
    public final ke9 a;
    public final me9 b;

    public le9(me9 me9Var, ke9 ke9Var) {
        this.b = me9Var;
        this.a = ke9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ke9 ke9Var = this.a;
        ke9Var.setLayerType(0, null);
        this.b.d.removeView(ke9Var);
    }
}
