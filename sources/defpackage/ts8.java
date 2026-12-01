package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class ts8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xs8 b;

    public ts8(xs8 xs8Var, byte b) {
        this.a = b;
        this.b = xs8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xs8 xs8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (xs8Var.getParent() != null) {
                    ((ViewGroup) xs8Var.getParent()).removeView(xs8Var);
                    return;
                }
                return;
            case 1:
                if (xs8Var.getParent() != null) {
                    ((ViewGroup) xs8Var.getParent()).removeView(xs8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (xs8Var.getParent() != null) {
                    ((ViewGroup) xs8Var.getParent()).removeView(xs8Var);
                    return;
                }
                return;
        }
    }
}
