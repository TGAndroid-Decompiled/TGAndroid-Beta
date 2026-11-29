package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class bk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final bl3 c;

    public bk3(bl3 bl3Var, float f, byte b) {
        this.a = b;
        this.c = bl3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        bl3 bl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bl3Var.x3 = null;
                bl3Var.P = false;
                bl3Var.R = true;
                bl3Var.S = true;
                bl3Var.fragmentView.invalidate();
                if (!bl3Var.L) {
                    i = 0;
                }
                bl3Var.A3 = -(hm.L(i + 48) - f);
                bl3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    al3[] al3VarArr = bl3Var.f0;
                    if (i2 < al3VarArr.length) {
                        al3 al3Var = al3VarArr[i2];
                        if (al3Var != null) {
                            al3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        bl3Var.fragmentView.requestLayout();
                        nk3 nk3Var = bl3Var.Y;
                        if (nk3Var != null && bl3Var.b.f) {
                            nk3Var.r.requestFocus();
                            hm.E3(bl3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                bl3Var.x3 = null;
                bl3Var.Q = 0;
                bl3Var.P = true;
                if (!bl3Var.L) {
                    i = 0;
                }
                bl3Var.A3 = hm.L(i + 48) - f;
                bl3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    al3[] al3VarArr2 = bl3Var.f0;
                    if (i3 < al3VarArr2.length) {
                        al3 al3Var2 = al3VarArr2[i3];
                        if (al3Var2 != null) {
                            al3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        bl3Var.F0.l(false, 1.0f);
                        bl3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
