package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hc9 extends AnimatorListenerAdapter {
    public final gc9 a;
    public final ic9 b;

    public hc9(ic9 ic9Var, gc9 gc9Var) {
        this.b = ic9Var;
        this.a = gc9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        gc9 gc9Var = this.a;
        gc9Var.setLayerType(0, null);
        this.b.d.removeView(gc9Var);
    }
}
