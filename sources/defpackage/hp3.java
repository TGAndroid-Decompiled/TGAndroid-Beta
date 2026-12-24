package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class hp3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final gq3 c;

    public hp3(gq3 gq3Var, float f, byte b) {
        this.a = b;
        this.c = gq3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        gq3 gq3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gq3Var.A3 = null;
                gq3Var.S = false;
                gq3Var.U = true;
                gq3Var.V = true;
                gq3Var.fragmentView.invalidate();
                if (!gq3Var.O) {
                    i = 0;
                }
                gq3Var.D3 = -(cn.M(i + 48) - f);
                gq3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    fq3[] fq3VarArr = gq3Var.i0;
                    if (i2 < fq3VarArr.length) {
                        fq3 fq3Var = fq3VarArr[i2];
                        if (fq3Var != null) {
                            fq3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        gq3Var.fragmentView.requestLayout();
                        tp3 tp3Var = gq3Var.b0;
                        if (tp3Var != null && gq3Var.b.f) {
                            tp3Var.r.requestFocus();
                            cn.I3(gq3Var.b0.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                gq3Var.A3 = null;
                gq3Var.T = 0;
                gq3Var.S = true;
                if (!gq3Var.O) {
                    i = 0;
                }
                gq3Var.D3 = cn.M(i + 48) - f;
                gq3Var.i0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    fq3[] fq3VarArr2 = gq3Var.i0;
                    if (i3 < fq3VarArr2.length) {
                        fq3 fq3Var2 = fq3VarArr2[i3];
                        if (fq3Var2 != null) {
                            fq3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        gq3Var.I0.l(false, 1.0f);
                        gq3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
