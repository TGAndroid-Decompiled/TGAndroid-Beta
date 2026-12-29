package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class lh5 extends AnimatorListenerAdapter {
    public final byte a;
    public final nh5 b;

    public lh5(nh5 nh5Var, byte b) {
        this.a = b;
        this.b = nh5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        nh5 nh5Var = this.b;
        switch (b) {
            case 0:
                nh5Var.I = false;
                nh5Var.invalidate();
                return;
            case 1:
                mh5 mh5Var = nh5Var.e0;
                if (!nh5Var.c0) {
                    f = 1.0f;
                }
                nh5Var.d0 = f;
                mh5Var.setAlpha(f);
                if (nh5Var.c0) {
                    i = 8;
                }
                mh5Var.setVisibility(i);
                nh5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                nh5Var.K0 = null;
                jh5 jh5Var = nh5Var.a;
                jh5Var.setRotationY(0.0f);
                if (!nh5Var.L0) {
                    jh5Var.d.a();
                    return;
                }
                return;
            case 3:
                nh5Var.I = false;
                return;
            default:
                nh5Var.I = false;
                return;
        }
    }
}
