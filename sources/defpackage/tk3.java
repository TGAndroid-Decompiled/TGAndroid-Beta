package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class tk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final sl3 c;

    public tk3(sl3 sl3Var, float f, byte b) {
        this.a = b;
        this.c = sl3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        sl3 sl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                sl3Var.x3 = null;
                sl3Var.P = false;
                sl3Var.R = true;
                sl3Var.S = true;
                sl3Var.fragmentView.invalidate();
                if (!sl3Var.L) {
                    i = 0;
                }
                sl3Var.A3 = -(pl.M(i + 48) - f);
                sl3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    rl3[] rl3VarArr = sl3Var.f0;
                    if (i2 < rl3VarArr.length) {
                        rl3 rl3Var = rl3VarArr[i2];
                        if (rl3Var != null) {
                            rl3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        sl3Var.fragmentView.requestLayout();
                        fl3 fl3Var = sl3Var.Y;
                        if (fl3Var != null && sl3Var.b.f) {
                            fl3Var.r.requestFocus();
                            pl.G3(sl3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                sl3Var.x3 = null;
                sl3Var.Q = 0;
                sl3Var.P = true;
                if (!sl3Var.L) {
                    i = 0;
                }
                sl3Var.A3 = pl.M(i + 48) - f;
                sl3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    rl3[] rl3VarArr2 = sl3Var.f0;
                    if (i3 < rl3VarArr2.length) {
                        rl3 rl3Var2 = rl3VarArr2[i3];
                        if (rl3Var2 != null) {
                            rl3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        sl3Var.F0.l(false, 1.0f);
                        sl3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
