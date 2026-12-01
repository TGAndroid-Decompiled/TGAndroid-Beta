package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class qs8 extends AnimatorListenerAdapter {
    public final byte a;
    public final us8 b;

    public qs8(us8 us8Var, byte b) {
        this.a = b;
        this.b = us8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        us8 us8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (us8Var.getParent() != null) {
                    ((ViewGroup) us8Var.getParent()).removeView(us8Var);
                    return;
                }
                return;
            case 1:
                if (us8Var.getParent() != null) {
                    ((ViewGroup) us8Var.getParent()).removeView(us8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (us8Var.getParent() != null) {
                    ((ViewGroup) us8Var.getParent()).removeView(us8Var);
                    return;
                }
                return;
        }
    }
}
