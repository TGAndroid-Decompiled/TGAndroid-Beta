package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dm3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final an3 c;

    public dm3(an3 an3Var, float f, byte b) {
        this.a = b;
        this.c = an3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        an3 an3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                an3Var.A3 = null;
                an3Var.S = false;
                an3Var.U = true;
                an3Var.V = true;
                an3Var.fragmentView.invalidate();
                if (!an3Var.O) {
                    i = 0;
                }
                an3Var.D3 = -(nm.M(i + 48) - f);
                an3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    zm3[] zm3VarArr = an3Var.i0;
                    if (i2 < zm3VarArr.length) {
                        zm3 zm3Var = zm3VarArr[i2];
                        if (zm3Var != null) {
                            zm3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        an3Var.fragmentView.requestLayout();
                        nm3 nm3Var = an3Var.b0;
                        if (nm3Var != null && an3Var.b.f) {
                            nm3Var.r.requestFocus();
                            nm.J3(an3Var.b0.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                an3Var.A3 = null;
                an3Var.T = 0;
                an3Var.S = true;
                if (!an3Var.O) {
                    i = 0;
                }
                an3Var.D3 = nm.M(i + 48) - f;
                an3Var.i0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    zm3[] zm3VarArr2 = an3Var.i0;
                    if (i3 < zm3VarArr2.length) {
                        zm3 zm3Var2 = zm3VarArr2[i3];
                        if (zm3Var2 != null) {
                            zm3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        an3Var.I0.l(false, 1.0f);
                        an3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
