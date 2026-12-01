package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class id5 extends AnimatorListenerAdapter {
    public final byte a;
    public final kd5 b;

    public id5(kd5 kd5Var, byte b) {
        this.a = b;
        this.b = kd5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                kd5Var.F = false;
                kd5Var.invalidate();
                return;
            case 1:
                jd5 jd5Var = kd5Var.b0;
                if (!kd5Var.W) {
                    f = 1.0f;
                }
                kd5Var.a0 = f;
                jd5Var.setAlpha(f);
                if (kd5Var.W) {
                    i = 8;
                }
                jd5Var.setVisibility(i);
                kd5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                kd5Var.H0 = null;
                gd5 gd5Var = kd5Var.a;
                gd5Var.setRotationY(0.0f);
                if (!kd5Var.I0) {
                    gd5Var.d.a();
                    return;
                }
                return;
            case 3:
                kd5Var.F = false;
                return;
            default:
                kd5Var.F = false;
                return;
        }
    }
}
