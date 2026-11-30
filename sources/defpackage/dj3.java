package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class dj3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final dk3 c;

    public dj3(dk3 dk3Var, float f, byte b) {
        this.a = b;
        this.c = dk3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        dk3 dk3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                dk3Var.x3 = null;
                dk3Var.P = false;
                dk3Var.R = true;
                dk3Var.S = true;
                dk3Var.fragmentView.invalidate();
                if (!dk3Var.L) {
                    i = 0;
                }
                dk3Var.A3 = -(gl.M(i + 48) - f);
                dk3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    ck3[] ck3VarArr = dk3Var.f0;
                    if (i2 < ck3VarArr.length) {
                        ck3 ck3Var = ck3VarArr[i2];
                        if (ck3Var != null) {
                            ck3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        dk3Var.fragmentView.requestLayout();
                        qj3 qj3Var = dk3Var.Y;
                        if (qj3Var != null && dk3Var.b.f) {
                            qj3Var.r.requestFocus();
                            gl.F3(dk3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                dk3Var.x3 = null;
                dk3Var.Q = 0;
                dk3Var.P = true;
                if (!dk3Var.L) {
                    i = 0;
                }
                dk3Var.A3 = gl.M(i + 48) - f;
                dk3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    ck3[] ck3VarArr2 = dk3Var.f0;
                    if (i3 < ck3VarArr2.length) {
                        ck3 ck3Var2 = ck3VarArr2[i3];
                        if (ck3Var2 != null) {
                            ck3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        dk3Var.F0.l(false, 1.0f);
                        dk3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
