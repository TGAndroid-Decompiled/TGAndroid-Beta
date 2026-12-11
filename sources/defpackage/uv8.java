package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class uv8 extends AnimatorListenerAdapter {
    public final byte a;
    public final yv8 b;

    public uv8(yv8 yv8Var, byte b) {
        this.a = b;
        this.b = yv8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yv8 yv8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (yv8Var.getParent() != null) {
                    ((ViewGroup) yv8Var.getParent()).removeView(yv8Var);
                    return;
                }
                return;
            case 1:
                if (yv8Var.getParent() != null) {
                    ((ViewGroup) yv8Var.getParent()).removeView(yv8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (yv8Var.getParent() != null) {
                    ((ViewGroup) yv8Var.getParent()).removeView(yv8Var);
                    return;
                }
                return;
        }
    }
}
