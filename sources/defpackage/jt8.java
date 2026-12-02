package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class jt8 extends AnimatorListenerAdapter {
    public final byte a;
    public final nt8 b;

    public jt8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (nt8Var.getParent() != null) {
                    ((ViewGroup) nt8Var.getParent()).removeView(nt8Var);
                    return;
                }
                return;
            case 1:
                if (nt8Var.getParent() != null) {
                    ((ViewGroup) nt8Var.getParent()).removeView(nt8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (nt8Var.getParent() != null) {
                    ((ViewGroup) nt8Var.getParent()).removeView(nt8Var);
                    return;
                }
                return;
        }
    }
}
