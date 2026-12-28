package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class nw8 extends AnimatorListenerAdapter {
    public final byte a;
    public final rw8 b;

    public nw8(rw8 rw8Var, byte b) {
        this.a = b;
        this.b = rw8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rw8 rw8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (rw8Var.getParent() != null) {
                    ((ViewGroup) rw8Var.getParent()).removeView(rw8Var);
                    return;
                }
                return;
            case 1:
                if (rw8Var.getParent() != null) {
                    ((ViewGroup) rw8Var.getParent()).removeView(rw8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (rw8Var.getParent() != null) {
                    ((ViewGroup) rw8Var.getParent()).removeView(rw8Var);
                    return;
                }
                return;
        }
    }
}
