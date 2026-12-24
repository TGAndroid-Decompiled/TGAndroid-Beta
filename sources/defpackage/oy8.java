package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class oy8 extends AnimatorListenerAdapter {
    public final byte a;
    public final sy8 b;

    public oy8(sy8 sy8Var, byte b) {
        this.a = b;
        this.b = sy8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sy8 sy8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (sy8Var.getParent() != null) {
                    ((ViewGroup) sy8Var.getParent()).removeView(sy8Var);
                    return;
                }
                return;
            case 1:
                if (sy8Var.getParent() != null) {
                    ((ViewGroup) sy8Var.getParent()).removeView(sy8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (sy8Var.getParent() != null) {
                    ((ViewGroup) sy8Var.getParent()).removeView(sy8Var);
                    return;
                }
                return;
        }
    }
}
