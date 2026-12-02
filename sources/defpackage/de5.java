package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class de5 extends AnimatorListenerAdapter {
    public final byte a;
    public final fe5 b;

    public de5(fe5 fe5Var, byte b) {
        this.a = b;
        this.b = fe5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                fe5Var.F = false;
                fe5Var.invalidate();
                return;
            case 1:
                ee5 ee5Var = fe5Var.b0;
                if (!fe5Var.W) {
                    f = 1.0f;
                }
                fe5Var.a0 = f;
                ee5Var.setAlpha(f);
                if (fe5Var.W) {
                    i = 8;
                }
                ee5Var.setVisibility(i);
                fe5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                fe5Var.H0 = null;
                be5 be5Var = fe5Var.a;
                be5Var.setRotationY(0.0f);
                if (!fe5Var.I0) {
                    be5Var.d.a();
                    return;
                }
                return;
            case 3:
                fe5Var.F = false;
                return;
            default:
                fe5Var.F = false;
                return;
        }
    }
}
