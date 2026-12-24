package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class f59 extends AnimatorListenerAdapter {
    public final byte a;
    public final k59 b;

    public f59(k59 k59Var, byte b) {
        this.a = b;
        this.b = k59Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k59 k59Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (k59Var.getParent() != null) {
                    ((ViewGroup) k59Var.getParent()).removeView(k59Var);
                    return;
                }
                return;
            case 1:
                if (k59Var.getParent() != null) {
                    ((ViewGroup) k59Var.getParent()).removeView(k59Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (k59Var.getParent() != null) {
                    ((ViewGroup) k59Var.getParent()).removeView(k59Var);
                    return;
                }
                return;
        }
    }
}
