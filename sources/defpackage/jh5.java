package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class jh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final lh5 b;

    public jh5(lh5 lh5Var, byte b) {
        this.a = b;
        this.b = lh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        lh5 lh5Var = this.b;
        switch (b) {
            case 0:
                lh5Var.I = false;
                lh5Var.invalidate();
                return;
            case 1:
                kh5 kh5Var = lh5Var.e0;
                if (!lh5Var.c0) {
                    f = 1.0f;
                }
                lh5Var.d0 = f;
                kh5Var.setAlpha(f);
                if (lh5Var.c0) {
                    i = 8;
                }
                kh5Var.setVisibility(i);
                lh5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                lh5Var.K0 = null;
                hh5 hh5Var = lh5Var.a;
                hh5Var.setRotationY(0.0f);
                if (!lh5Var.L0) {
                    hh5Var.d.a();
                    return;
                }
                return;
            case 3:
                lh5Var.I = false;
                return;
            default:
                lh5Var.I = false;
                return;
        }
    }
}
