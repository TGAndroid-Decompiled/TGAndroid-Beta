package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class md9 extends AnimatorListenerAdapter {
    public final ld9 a;
    public final nd9 b;

    public md9(nd9 nd9Var, ld9 ld9Var) {
        this.b = nd9Var;
        this.a = ld9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ld9 ld9Var = this.a;
        ld9Var.setLayerType(0, null);
        this.b.d.removeView(ld9Var);
    }
}
