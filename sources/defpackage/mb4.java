package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class mb4 extends AnimatorListenerAdapter {
    public final ob4 a;

    public mb4(ob4 ob4Var) {
        this.a = ob4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ob4 ob4Var = this.a;
        if (ob4Var.r) {
            ob4Var.d.setVisibility(4);
        } else {
            ob4Var.e.setVisibility(4);
        }
    }
}
