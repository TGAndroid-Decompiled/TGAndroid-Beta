package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final am3 c;

    public bl3(am3 am3Var, float f, byte b) {
        this.a = b;
        this.c = am3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        am3 am3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                am3Var.x3 = null;
                am3Var.P = false;
                am3Var.R = true;
                am3Var.S = true;
                am3Var.fragmentView.invalidate();
                if (!am3Var.L) {
                    i = 0;
                }
                am3Var.A3 = -(am.M(i + 48) - f);
                am3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    zl3[] zl3VarArr = am3Var.f0;
                    if (i2 < zl3VarArr.length) {
                        zl3 zl3Var = zl3VarArr[i2];
                        if (zl3Var != null) {
                            zl3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        am3Var.fragmentView.requestLayout();
                        nl3 nl3Var = am3Var.Y;
                        if (nl3Var != null && am3Var.b.f) {
                            nl3Var.r.requestFocus();
                            am.H3(am3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                am3Var.x3 = null;
                am3Var.Q = 0;
                am3Var.P = true;
                if (!am3Var.L) {
                    i = 0;
                }
                am3Var.A3 = am.M(i + 48) - f;
                am3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    zl3[] zl3VarArr2 = am3Var.f0;
                    if (i3 < zl3VarArr2.length) {
                        zl3 zl3Var2 = zl3VarArr2[i3];
                        if (zl3Var2 != null) {
                            zl3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        am3Var.F0.l(false, 1.0f);
                        am3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
