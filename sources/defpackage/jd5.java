package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jd5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ld5 b;

    public jd5(ld5 ld5Var, byte b) {
        this.a = b;
        this.b = ld5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        ld5 ld5Var = this.b;
        switch (b) {
            case 0:
                ld5Var.F = false;
                ld5Var.invalidate();
                return;
            case 1:
                kd5 kd5Var = ld5Var.b0;
                if (!ld5Var.W) {
                    f = 1.0f;
                }
                ld5Var.a0 = f;
                kd5Var.setAlpha(f);
                if (ld5Var.W) {
                    i = 8;
                }
                kd5Var.setVisibility(i);
                ld5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                ld5Var.H0 = null;
                hd5 hd5Var = ld5Var.a;
                hd5Var.setRotationY(0.0f);
                if (!ld5Var.I0) {
                    hd5Var.d.a();
                    return;
                }
                return;
            case 3:
                ld5Var.F = false;
                return;
            default:
                ld5Var.F = false;
                return;
        }
    }
}
