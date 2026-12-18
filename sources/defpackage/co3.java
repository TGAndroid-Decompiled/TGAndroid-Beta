package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class co3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final bp3 c;

    public co3(bp3 bp3Var, float f, byte b) {
        this.a = b;
        this.c = bp3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        bp3 bp3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                bp3Var.A3 = null;
                bp3Var.S = false;
                bp3Var.U = true;
                bp3Var.V = true;
                bp3Var.fragmentView.invalidate();
                if (!bp3Var.O) {
                    i = 0;
                }
                bp3Var.D3 = -(cm.M(i + 48) - f);
                bp3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    ap3[] ap3VarArr = bp3Var.i0;
                    if (i2 < ap3VarArr.length) {
                        ap3 ap3Var = ap3VarArr[i2];
                        if (ap3Var != null) {
                            ap3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        bp3Var.fragmentView.requestLayout();
                        oo3 oo3Var = bp3Var.b0;
                        if (oo3Var != null && bp3Var.b.f) {
                            oo3Var.r.requestFocus();
                            cm.H3(bp3Var.b0.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                bp3Var.A3 = null;
                bp3Var.T = 0;
                bp3Var.S = true;
                if (!bp3Var.O) {
                    i = 0;
                }
                bp3Var.D3 = cm.M(i + 48) - f;
                bp3Var.i0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    ap3[] ap3VarArr2 = bp3Var.i0;
                    if (i3 < ap3VarArr2.length) {
                        ap3 ap3Var2 = ap3VarArr2[i3];
                        if (ap3Var2 != null) {
                            ap3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        bp3Var.I0.l(false, 1.0f);
                        bp3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
