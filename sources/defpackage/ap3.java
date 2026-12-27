package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ap3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final zp3 c;

    public ap3(zp3 zp3Var, float f, byte b) {
        this.a = b;
        this.c = zp3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        zp3 zp3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                zp3Var.A3 = null;
                zp3Var.S = false;
                zp3Var.U = true;
                zp3Var.V = true;
                zp3Var.fragmentView.invalidate();
                if (!zp3Var.O) {
                    i = 0;
                }
                zp3Var.D3 = -(an.M(i + 48) - f);
                zp3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    yp3[] yp3VarArr = zp3Var.i0;
                    if (i2 < yp3VarArr.length) {
                        yp3 yp3Var = yp3VarArr[i2];
                        if (yp3Var != null) {
                            yp3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        zp3Var.fragmentView.requestLayout();
                        mp3 mp3Var = zp3Var.b0;
                        if (mp3Var != null && zp3Var.b.f) {
                            mp3Var.r.requestFocus();
                            an.J3(zp3Var.b0.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                zp3Var.A3 = null;
                zp3Var.T = 0;
                zp3Var.S = true;
                if (!zp3Var.O) {
                    i = 0;
                }
                zp3Var.D3 = an.M(i + 48) - f;
                zp3Var.i0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    yp3[] yp3VarArr2 = zp3Var.i0;
                    if (i3 < yp3VarArr2.length) {
                        yp3 yp3Var2 = yp3VarArr2[i3];
                        if (yp3Var2 != null) {
                            yp3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        zp3Var.I0.l(false, 1.0f);
                        zp3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
