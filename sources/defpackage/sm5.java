package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final um5 b;

    public sm5(um5 um5Var, byte b) {
        this.a = b;
        this.b = um5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        um5 um5Var = this.b;
        switch (b) {
            case 0:
                um5Var.I = false;
                um5Var.invalidate();
                return;
            case 1:
                tm5 tm5Var = um5Var.e0;
                if (!um5Var.c0) {
                    f = 1.0f;
                }
                um5Var.d0 = f;
                tm5Var.setAlpha(f);
                if (um5Var.c0) {
                    i = 8;
                }
                tm5Var.setVisibility(i);
                um5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                um5Var.K0 = null;
                qm5 qm5Var = um5Var.a;
                qm5Var.setRotationY(0.0f);
                if (!um5Var.L0) {
                    qm5Var.d.a();
                    return;
                }
                return;
            case 3:
                um5Var.I = false;
                return;
            default:
                um5Var.I = false;
                return;
        }
    }
}
