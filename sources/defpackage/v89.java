package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v89 extends AnimatorListenerAdapter {
    public final u89 a;
    public final w89 b;

    public v89(w89 w89Var, u89 u89Var) {
        this.b = w89Var;
        this.a = u89Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        u89 u89Var = this.a;
        u89Var.setLayerType(0, null);
        this.b.d.removeView(u89Var);
    }
}
