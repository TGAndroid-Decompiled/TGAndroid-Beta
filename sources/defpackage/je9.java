package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class je9 extends AnimatorListenerAdapter {
    public final ie9 a;
    public final ke9 b;

    public je9(ke9 ke9Var, ie9 ie9Var) {
        this.b = ke9Var;
        this.a = ie9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ie9 ie9Var = this.a;
        ie9Var.setLayerType(0, null);
        this.b.d.removeView(ie9Var);
    }
}
