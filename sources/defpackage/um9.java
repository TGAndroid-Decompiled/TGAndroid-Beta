package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class um9 extends AnimatorListenerAdapter {
    public final tm9 a;
    public final vm9 b;

    public um9(vm9 vm9Var, tm9 tm9Var) {
        this.b = vm9Var;
        this.a = tm9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        tm9 tm9Var = this.a;
        tm9Var.setLayerType(0, null);
        this.b.d.removeView(tm9Var);
    }
}
