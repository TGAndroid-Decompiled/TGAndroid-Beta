package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
public final class ey8 extends AnimatorListenerAdapter {
    public final byte a;
    public final iy8 b;

    public ey8(iy8 iy8Var, byte b) {
        this.a = b;
        this.b = iy8Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        iy8 iy8Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (iy8Var.getParent() != null) {
                    ((ViewGroup) iy8Var.getParent()).removeView(iy8Var);
                    return;
                }
                return;
            case 1:
                if (iy8Var.getParent() != null) {
                    ((ViewGroup) iy8Var.getParent()).removeView(iy8Var);
                    return;
                }
                return;
            default:
                super.onAnimationEnd(animator);
                if (iy8Var.getParent() != null) {
                    ((ViewGroup) iy8Var.getParent()).removeView(iy8Var);
                    return;
                }
                return;
        }
    }
}
