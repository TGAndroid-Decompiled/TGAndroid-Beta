package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gg9 extends AnimatorListenerAdapter {
    public final fg9 a;
    public final hg9 b;

    public gg9(hg9 hg9Var, fg9 fg9Var) {
        this.b = hg9Var;
        this.a = fg9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        fg9 fg9Var = this.a;
        fg9Var.setLayerType(0, null);
        this.b.d.removeView(fg9Var);
    }
}
