package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ec5 b;

    public cc5(ec5 ec5Var, byte b) {
        this.a = b;
        this.b = ec5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        ec5 ec5Var = this.b;
        switch (b) {
            case 0:
                ec5Var.F = false;
                ec5Var.invalidate();
                return;
            case 1:
                dc5 dc5Var = ec5Var.b0;
                if (!ec5Var.W) {
                    f = 1.0f;
                }
                ec5Var.a0 = f;
                dc5Var.setAlpha(f);
                if (ec5Var.W) {
                    i = 8;
                }
                dc5Var.setVisibility(i);
                ec5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                ec5Var.H0 = null;
                ac5 ac5Var = ec5Var.a;
                ac5Var.setRotationY(0.0f);
                if (!ec5Var.I0) {
                    ac5Var.d.a();
                    return;
                }
                return;
            case 3:
                ec5Var.F = false;
                return;
            default:
                ec5Var.F = false;
                return;
        }
    }
}
