package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class cm3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final zm3 c;

    public cm3(zm3 zm3Var, float f, byte b) {
        this.a = b;
        this.c = zm3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        zm3 zm3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zm3Var.A3 = null;
                zm3Var.S = false;
                zm3Var.U = true;
                zm3Var.V = true;
                zm3Var.fragmentView.invalidate();
                if (!zm3Var.O) {
                    i = 0;
                }
                zm3Var.D3 = -(nm.M(i + 48) - f);
                zm3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    ym3[] ym3VarArr = zm3Var.i0;
                    if (i2 < ym3VarArr.length) {
                        ym3 ym3Var = ym3VarArr[i2];
                        if (ym3Var != null) {
                            ym3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        zm3Var.fragmentView.requestLayout();
                        mm3 mm3Var = zm3Var.b0;
                        if (mm3Var != null && zm3Var.b.f) {
                            mm3Var.r.requestFocus();
                            nm.J3(zm3Var.b0.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                zm3Var.A3 = null;
                zm3Var.T = 0;
                zm3Var.S = true;
                if (!zm3Var.O) {
                    i = 0;
                }
                zm3Var.D3 = nm.M(i + 48) - f;
                zm3Var.i0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    ym3[] ym3VarArr2 = zm3Var.i0;
                    if (i3 < ym3VarArr2.length) {
                        ym3 ym3Var2 = ym3VarArr2[i3];
                        if (ym3Var2 != null) {
                            ym3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        zm3Var.I0.l(false, 1.0f);
                        zm3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
