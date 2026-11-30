package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class hq8 extends AnimatorListenerAdapter {
    public final byte a;
    public final lq8 b;

    public hq8(lq8 lq8Var, byte b) {
        this.a = b;
        this.b = lq8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lq8 lq8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (lq8Var.getParent() != null) {
                    ((ViewGroup) lq8Var.getParent()).removeView(lq8Var);
                    return;
                }
                return;
            case 1:
                if (lq8Var.getParent() != null) {
                    ((ViewGroup) lq8Var.getParent()).removeView(lq8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (lq8Var.getParent() != null) {
                    ((ViewGroup) lq8Var.getParent()).removeView(lq8Var);
                    return;
                }
                return;
        }
    }
}
