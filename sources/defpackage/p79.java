package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class p79 extends AnimatorListenerAdapter {
    public final o79 a;
    public final q79 b;

    public p79(q79 q79Var, o79 o79Var) {
        this.b = q79Var;
        this.a = o79Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        o79 o79Var = this.a;
        o79Var.setLayerType(0, null);
        this.b.d.removeView(o79Var);
    }
}
