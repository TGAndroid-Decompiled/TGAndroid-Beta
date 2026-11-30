package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class pr8 extends AnimatorListenerAdapter {
    public final byte a;
    public final tr8 b;

    public pr8(tr8 tr8Var, byte b) {
        this.a = b;
        this.b = tr8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tr8 tr8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (tr8Var.getParent() != null) {
                    ((ViewGroup) tr8Var.getParent()).removeView(tr8Var);
                    return;
                }
                return;
            case 1:
                if (tr8Var.getParent() != null) {
                    ((ViewGroup) tr8Var.getParent()).removeView(tr8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (tr8Var.getParent() != null) {
                    ((ViewGroup) tr8Var.getParent()).removeView(tr8Var);
                    return;
                }
                return;
        }
    }
}
