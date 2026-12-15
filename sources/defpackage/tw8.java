package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class tw8 extends AnimatorListenerAdapter {
    public final byte a;
    public final xw8 b;

    public tw8(xw8 xw8Var, byte b) {
        this.a = b;
        this.b = xw8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xw8 xw8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (xw8Var.getParent() != null) {
                    ((ViewGroup) xw8Var.getParent()).removeView(xw8Var);
                    return;
                }
                return;
            case 1:
                if (xw8Var.getParent() != null) {
                    ((ViewGroup) xw8Var.getParent()).removeView(xw8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (xw8Var.getParent() != null) {
                    ((ViewGroup) xw8Var.getParent()).removeView(xw8Var);
                    return;
                }
                return;
        }
    }
}
