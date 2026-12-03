package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class it8 extends AnimatorListenerAdapter {
    public final byte a;
    public final mt8 b;

    public it8(mt8 mt8Var, byte b) {
        this.a = b;
        this.b = mt8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mt8 mt8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (mt8Var.getParent() != null) {
                    ((ViewGroup) mt8Var.getParent()).removeView(mt8Var);
                    return;
                }
                return;
            case 1:
                if (mt8Var.getParent() != null) {
                    ((ViewGroup) mt8Var.getParent()).removeView(mt8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (mt8Var.getParent() != null) {
                    ((ViewGroup) mt8Var.getParent()).removeView(mt8Var);
                    return;
                }
                return;
        }
    }
}
