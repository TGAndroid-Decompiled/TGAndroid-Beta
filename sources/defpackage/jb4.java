package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jb4 extends AnimatorListenerAdapter {
    public final lb4 a;

    public jb4(lb4 lb4Var) {
        this.a = lb4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        lb4 lb4Var = this.a;
        if (lb4Var.r) {
            lb4Var.d.setVisibility(4);
        } else {
            lb4Var.e.setVisibility(4);
        }
    }
}
