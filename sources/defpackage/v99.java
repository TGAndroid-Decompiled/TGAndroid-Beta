package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class v99 extends AnimatorListenerAdapter {
    public final u99 a;
    public final w99 b;

    public v99(w99 w99Var, u99 u99Var) {
        this.b = w99Var;
        this.a = u99Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        u99 u99Var = this.a;
        u99Var.setLayerType(0, null);
        this.b.d.removeView(u99Var);
    }
}
