package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final bm3 c;

    public cl3(bm3 bm3Var, float f, byte b) {
        this.a = b;
        this.c = bm3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        bm3 bm3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bm3Var.x3 = null;
                bm3Var.P = false;
                bm3Var.R = true;
                bm3Var.S = true;
                bm3Var.fragmentView.invalidate();
                if (!bm3Var.L) {
                    i = 0;
                }
                bm3Var.A3 = -(bm.M(i + 48) - f);
                bm3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    am3[] am3VarArr = bm3Var.f0;
                    if (i2 < am3VarArr.length) {
                        am3 am3Var = am3VarArr[i2];
                        if (am3Var != null) {
                            am3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        bm3Var.fragmentView.requestLayout();
                        ol3 ol3Var = bm3Var.Y;
                        if (ol3Var != null && bm3Var.b.f) {
                            ol3Var.r.requestFocus();
                            bm.H3(bm3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                bm3Var.x3 = null;
                bm3Var.Q = 0;
                bm3Var.P = true;
                if (!bm3Var.L) {
                    i = 0;
                }
                bm3Var.A3 = bm.M(i + 48) - f;
                bm3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    am3[] am3VarArr2 = bm3Var.f0;
                    if (i3 < am3VarArr2.length) {
                        am3 am3Var2 = am3VarArr2[i3];
                        if (am3Var2 != null) {
                            am3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        bm3Var.F0.l(false, 1.0f);
                        bm3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
