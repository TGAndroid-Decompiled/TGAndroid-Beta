package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class dw8 extends AnimatorListenerAdapter {
    public final byte a;
    public final hw8 b;

    public dw8(hw8 hw8Var, byte b) {
        this.a = b;
        this.b = hw8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hw8 hw8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (hw8Var.getParent() != null) {
                    ((ViewGroup) hw8Var.getParent()).removeView(hw8Var);
                    return;
                }
                return;
            case 1:
                if (hw8Var.getParent() != null) {
                    ((ViewGroup) hw8Var.getParent()).removeView(hw8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (hw8Var.getParent() != null) {
                    ((ViewGroup) hw8Var.getParent()).removeView(hw8Var);
                    return;
                }
                return;
        }
    }
}
