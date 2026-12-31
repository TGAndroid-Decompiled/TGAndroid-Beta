package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class et8 extends AnimatorListenerAdapter {
    public final byte a;
    public final it8 b;

    public et8(it8 it8Var, byte b) {
        this.a = b;
        this.b = it8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        it8 it8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (it8Var.getParent() != null) {
                    ((ViewGroup) it8Var.getParent()).removeView(it8Var);
                    return;
                }
                return;
            case 1:
                if (it8Var.getParent() != null) {
                    ((ViewGroup) it8Var.getParent()).removeView(it8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (it8Var.getParent() != null) {
                    ((ViewGroup) it8Var.getParent()).removeView(it8Var);
                    return;
                }
                return;
        }
    }
}
