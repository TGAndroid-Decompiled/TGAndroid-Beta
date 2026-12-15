package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ie9 extends AnimatorListenerAdapter {
    public final he9 a;
    public final je9 b;

    public ie9(je9 je9Var, he9 he9Var) {
        this.b = je9Var;
        this.a = he9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        he9 he9Var = this.a;
        he9Var.setLayerType(0, null);
        this.b.d.removeView(he9Var);
    }
}
