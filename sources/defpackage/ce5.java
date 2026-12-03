package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ce5 extends AnimatorListenerAdapter {
    public final byte a;
    public final ee5 b;

    public ce5(ee5 ee5Var, byte b) {
        this.a = b;
        this.b = ee5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        ee5 ee5Var = this.b;
        switch (b) {
            case 0:
                ee5Var.F = false;
                ee5Var.invalidate();
                return;
            case 1:
                de5 de5Var = ee5Var.b0;
                if (!ee5Var.W) {
                    f = 1.0f;
                }
                ee5Var.a0 = f;
                de5Var.setAlpha(f);
                if (ee5Var.W) {
                    i = 8;
                }
                de5Var.setVisibility(i);
                ee5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                ee5Var.H0 = null;
                ae5 ae5Var = ee5Var.a;
                ae5Var.setRotationY(0.0f);
                if (!ee5Var.I0) {
                    ae5Var.d.a();
                    return;
                }
                return;
            case 3:
                ee5Var.F = false;
                return;
            default:
                ee5Var.F = false;
                return;
        }
    }
}
