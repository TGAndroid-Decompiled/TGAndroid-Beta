package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class sk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final rl3 c;

    public sk3(rl3 rl3Var, float f, byte b) {
        this.a = b;
        this.c = rl3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        rl3 rl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                rl3Var.x3 = null;
                rl3Var.P = false;
                rl3Var.R = true;
                rl3Var.S = true;
                rl3Var.fragmentView.invalidate();
                if (!rl3Var.L) {
                    i = 0;
                }
                rl3Var.A3 = -(ol.M(i + 48) - f);
                rl3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    ql3[] ql3VarArr = rl3Var.f0;
                    if (i2 < ql3VarArr.length) {
                        ql3 ql3Var = ql3VarArr[i2];
                        if (ql3Var != null) {
                            ql3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        rl3Var.fragmentView.requestLayout();
                        el3 el3Var = rl3Var.Y;
                        if (el3Var != null && rl3Var.b.f) {
                            el3Var.r.requestFocus();
                            ol.F3(rl3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                rl3Var.x3 = null;
                rl3Var.Q = 0;
                rl3Var.P = true;
                if (!rl3Var.L) {
                    i = 0;
                }
                rl3Var.A3 = ol.M(i + 48) - f;
                rl3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    ql3[] ql3VarArr2 = rl3Var.f0;
                    if (i3 < ql3VarArr2.length) {
                        ql3 ql3Var2 = ql3VarArr2[i3];
                        if (ql3Var2 != null) {
                            ql3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        rl3Var.F0.l(false, 1.0f);
                        rl3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
