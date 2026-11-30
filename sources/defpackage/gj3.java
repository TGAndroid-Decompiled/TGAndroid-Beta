package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class gj3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final gk3 c;

    public gj3(gk3 gk3Var, float f, byte b) {
        this.a = b;
        this.c = gk3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        gk3 gk3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gk3Var.x3 = null;
                gk3Var.P = false;
                gk3Var.R = true;
                gk3Var.S = true;
                gk3Var.fragmentView.invalidate();
                if (!gk3Var.L) {
                    i = 0;
                }
                gk3Var.A3 = -(hl.M(i + 48) - f);
                gk3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    fk3[] fk3VarArr = gk3Var.f0;
                    if (i2 < fk3VarArr.length) {
                        fk3 fk3Var = fk3VarArr[i2];
                        if (fk3Var != null) {
                            fk3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        gk3Var.fragmentView.requestLayout();
                        sj3 sj3Var = gk3Var.Y;
                        if (sj3Var != null && gk3Var.b.f) {
                            sj3Var.r.requestFocus();
                            hl.F3(gk3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                gk3Var.x3 = null;
                gk3Var.Q = 0;
                gk3Var.P = true;
                if (!gk3Var.L) {
                    i = 0;
                }
                gk3Var.A3 = hl.M(i + 48) - f;
                gk3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    fk3[] fk3VarArr2 = gk3Var.f0;
                    if (i3 < fk3VarArr2.length) {
                        fk3 fk3Var2 = fk3VarArr2[i3];
                        if (fk3Var2 != null) {
                            fk3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        gk3Var.F0.l(false, 1.0f);
                        gk3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
