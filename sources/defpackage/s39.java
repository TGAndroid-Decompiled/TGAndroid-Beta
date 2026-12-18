package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class s39 extends AnimatorListenerAdapter {
    public final byte a;
    public final w39 b;

    public s39(w39 w39Var, byte b) {
        this.a = b;
        this.b = w39Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w39 w39Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (w39Var.getParent() != null) {
                    ((ViewGroup) w39Var.getParent()).removeView(w39Var);
                    return;
                }
                return;
            case 1:
                if (w39Var.getParent() != null) {
                    ((ViewGroup) w39Var.getParent()).removeView(w39Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (w39Var.getParent() != null) {
                    ((ViewGroup) w39Var.getParent()).removeView(w39Var);
                    return;
                }
                return;
        }
    }
}
