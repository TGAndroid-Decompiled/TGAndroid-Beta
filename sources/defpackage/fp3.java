package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class fp3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final eq3 c;

    public fp3(eq3 eq3Var, float f, byte b) {
        this.a = b;
        this.c = eq3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        eq3 eq3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                eq3Var.A3 = null;
                eq3Var.S = false;
                eq3Var.U = true;
                eq3Var.V = true;
                eq3Var.fragmentView.invalidate();
                if (!eq3Var.O) {
                    i = 0;
                }
                eq3Var.D3 = -(cn.M(i + 48) - f);
                eq3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    dq3[] dq3VarArr = eq3Var.i0;
                    if (i2 < dq3VarArr.length) {
                        dq3 dq3Var = dq3VarArr[i2];
                        if (dq3Var != null) {
                            dq3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        eq3Var.fragmentView.requestLayout();
                        rp3 rp3Var = eq3Var.b0;
                        if (rp3Var != null && eq3Var.b.f) {
                            rp3Var.r.requestFocus();
                            cn.I3(eq3Var.b0.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                eq3Var.A3 = null;
                eq3Var.T = 0;
                eq3Var.S = true;
                if (!eq3Var.O) {
                    i = 0;
                }
                eq3Var.D3 = cn.M(i + 48) - f;
                eq3Var.i0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    dq3[] dq3VarArr2 = eq3Var.i0;
                    if (i3 < dq3VarArr2.length) {
                        dq3 dq3Var2 = dq3VarArr2[i3];
                        if (dq3Var2 != null) {
                            dq3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        eq3Var.I0.l(false, 1.0f);
                        eq3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
