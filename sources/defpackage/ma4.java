package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ma4 extends AnimatorListenerAdapter {
    public final oa4 a;

    public ma4(oa4 oa4Var) {
        this.a = oa4Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        oa4 oa4Var = this.a;
        if (oa4Var.r) {
            oa4Var.d.setVisibility(4);
        } else {
            oa4Var.e.setVisibility(4);
        }
    }
}
