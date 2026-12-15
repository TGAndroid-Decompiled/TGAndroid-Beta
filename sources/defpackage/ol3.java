package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class ol3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final nm3 c;

    public ol3(nm3 nm3Var, float f, byte b) {
        this.a = b;
        this.c = nm3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        nm3 nm3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                nm3Var.x3 = null;
                nm3Var.P = false;
                nm3Var.R = true;
                nm3Var.S = true;
                nm3Var.fragmentView.invalidate();
                if (!nm3Var.L) {
                    i = 0;
                }
                nm3Var.A3 = -(bm.M(i + 48) - f);
                nm3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    mm3[] mm3VarArr = nm3Var.f0;
                    if (i2 < mm3VarArr.length) {
                        mm3 mm3Var = mm3VarArr[i2];
                        if (mm3Var != null) {
                            mm3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        nm3Var.fragmentView.requestLayout();
                        am3 am3Var = nm3Var.Y;
                        if (am3Var != null && nm3Var.b.f) {
                            am3Var.r.requestFocus();
                            bm.H3(nm3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                nm3Var.x3 = null;
                nm3Var.Q = 0;
                nm3Var.P = true;
                if (!nm3Var.L) {
                    i = 0;
                }
                nm3Var.A3 = bm.M(i + 48) - f;
                nm3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    mm3[] mm3VarArr2 = nm3Var.f0;
                    if (i3 < mm3VarArr2.length) {
                        mm3 mm3Var2 = mm3VarArr2[i3];
                        if (mm3Var2 != null) {
                            mm3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        nm3Var.F0.l(false, 1.0f);
                        nm3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
