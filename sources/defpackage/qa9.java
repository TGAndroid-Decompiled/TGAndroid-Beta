package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class qa9 extends AnimatorListenerAdapter {
    public final pa9 a;
    public final ra9 b;

    public qa9(ra9 ra9Var, pa9 pa9Var) {
        this.b = ra9Var;
        this.a = pa9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        pa9 pa9Var = this.a;
        pa9Var.setLayerType(0, null);
        this.b.d.removeView(pa9Var);
    }
}
