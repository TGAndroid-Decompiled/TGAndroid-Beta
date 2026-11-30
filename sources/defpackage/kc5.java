package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class kc5 extends AnimatorListenerAdapter {
    public final byte a;
    public final mc5 b;

    public kc5(mc5 mc5Var, byte b) {
        this.a = b;
        this.b = mc5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                mc5Var.F = false;
                mc5Var.invalidate();
                return;
            case 1:
                lc5 lc5Var = mc5Var.b0;
                if (!mc5Var.W) {
                    f = 1.0f;
                }
                mc5Var.a0 = f;
                lc5Var.setAlpha(f);
                if (mc5Var.W) {
                    i = 8;
                }
                lc5Var.setVisibility(i);
                mc5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                mc5Var.H0 = null;
                ic5 ic5Var = mc5Var.a;
                ic5Var.setRotationY(0.0f);
                if (!mc5Var.I0) {
                    ic5Var.d.a();
                    return;
                }
                return;
            case 3:
                mc5Var.F = false;
                return;
            default:
                mc5Var.F = false;
                return;
        }
    }
}
