package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nm5 extends AnimatorListenerAdapter {
    public final byte a;
    public final pm5 b;

    public nm5(pm5 pm5Var, byte b) {
        this.a = b;
        this.b = pm5Var;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = 0.0f;
        int i = 0;
        pm5 pm5Var = this.b;
        switch (b) {
            case 0:
                pm5Var.I = false;
                pm5Var.invalidate();
                return;
            case 1:
                om5 om5Var = pm5Var.e0;
                if (!pm5Var.c0) {
                    f = 1.0f;
                }
                pm5Var.d0 = f;
                om5Var.setAlpha(f);
                if (pm5Var.c0) {
                    i = 8;
                }
                om5Var.setVisibility(i);
                pm5Var.a.invalidate();
                return;
            case 2:
                super.onAnimationEnd(animator);
                pm5Var.K0 = null;
                lm5 lm5Var = pm5Var.a;
                lm5Var.setRotationY(0.0f);
                if (!pm5Var.L0) {
                    lm5Var.d.a();
                    return;
                }
                return;
            case 3:
                pm5Var.I = false;
                return;
            default:
                pm5Var.I = false;
                return;
        }
    }
}
