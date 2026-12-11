package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dd9 extends AnimatorListenerAdapter {
    public final cd9 a;
    public final ed9 b;

    public dd9(ed9 ed9Var, cd9 cd9Var) {
        this.b = ed9Var;
        this.a = cd9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        cd9 cd9Var = this.a;
        cd9Var.setLayerType(0, null);
        this.b.d.removeView(cd9Var);
    }
}
