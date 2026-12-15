package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class pl3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final om3 c;

    public pl3(om3 om3Var, float f, byte b) {
        this.a = b;
        this.c = om3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        om3 om3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                om3Var.x3 = null;
                om3Var.P = false;
                om3Var.R = true;
                om3Var.S = true;
                om3Var.fragmentView.invalidate();
                if (!om3Var.L) {
                    i = 0;
                }
                om3Var.A3 = -(bm.M(i + 48) - f);
                om3Var.f0[0].setTranslationY(0.0f);
                while (true) {
                    nm3[] nm3VarArr = om3Var.f0;
                    if (i2 < nm3VarArr.length) {
                        nm3 nm3Var = nm3VarArr[i2];
                        if (nm3Var != null) {
                            nm3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        om3Var.fragmentView.requestLayout();
                        bm3 bm3Var = om3Var.Y;
                        if (bm3Var != null && om3Var.b.f) {
                            bm3Var.r.requestFocus();
                            bm.H3(om3Var.Y.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                om3Var.x3 = null;
                om3Var.Q = 0;
                om3Var.P = true;
                if (!om3Var.L) {
                    i = 0;
                }
                om3Var.A3 = bm.M(i + 48) - f;
                om3Var.f0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    nm3[] nm3VarArr2 = om3Var.f0;
                    if (i3 < nm3VarArr2.length) {
                        nm3 nm3Var2 = nm3VarArr2[i3];
                        if (nm3Var2 != null) {
                            nm3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        om3Var.F0.l(false, 1.0f);
                        om3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
