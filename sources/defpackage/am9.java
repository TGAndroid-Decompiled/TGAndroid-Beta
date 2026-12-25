package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class am9 extends AnimatorListenerAdapter {
    public final zl9 a;
    public final bm9 b;

    public am9(bm9 bm9Var, zl9 zl9Var) {
        this.b = bm9Var;
        this.a = zl9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zl9 zl9Var = this.a;
        zl9Var.setLayerType(0, null);
        this.b.d.removeView(zl9Var);
    }
}
