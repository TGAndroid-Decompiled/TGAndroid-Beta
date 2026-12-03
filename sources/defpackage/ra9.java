package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ra9 extends AnimatorListenerAdapter {
    public final qa9 a;
    public final sa9 b;

    public ra9(sa9 sa9Var, qa9 qa9Var) {
        this.b = sa9Var;
        this.a = qa9Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        qa9 qa9Var = this.a;
        qa9Var.setLayerType(0, null);
        this.b.d.removeView(qa9Var);
    }
}
