package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class us8 extends AnimatorListenerAdapter {
    public final byte a;
    public final ys8 b;

    public us8(ys8 ys8Var, byte b) {
        this.a = b;
        this.b = ys8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ys8 ys8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (ys8Var.getParent() != null) {
                    ((ViewGroup) ys8Var.getParent()).removeView(ys8Var);
                    return;
                }
                return;
            case 1:
                if (ys8Var.getParent() != null) {
                    ((ViewGroup) ys8Var.getParent()).removeView(ys8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (ys8Var.getParent() != null) {
                    ((ViewGroup) ys8Var.getParent()).removeView(ys8Var);
                    return;
                }
                return;
        }
    }
}
