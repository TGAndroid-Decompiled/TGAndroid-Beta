package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class nk3 extends AnimatorListenerAdapter {
    public final byte a;
    public final float b;
    public final jl3 c;

    public nk3(jl3 jl3Var, float f, byte b) {
        this.a = b;
        this.c = jl3Var;
        this.b = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = 81;
        int i2 = 0;
        jl3 jl3Var = this.c;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jl3Var.A3 = null;
                jl3Var.S = false;
                jl3Var.U = true;
                jl3Var.V = true;
                jl3Var.fragmentView.invalidate();
                if (!jl3Var.O) {
                    i = 0;
                }
                jl3Var.D3 = -(pm.M(i + 48) - f);
                jl3Var.i0[0].setTranslationY(0.0f);
                while (true) {
                    il3[] il3VarArr = jl3Var.i0;
                    if (i2 < il3VarArr.length) {
                        il3 il3Var = il3VarArr[i2];
                        if (il3Var != null) {
                            il3Var.a.requestLayout();
                        }
                        i2++;
                    } else {
                        jl3Var.fragmentView.requestLayout();
                        xk3 xk3Var = jl3Var.b0;
                        if (xk3Var != null && jl3Var.b.f) {
                            xk3Var.r.requestFocus();
                            pm.J3(jl3Var.b0.r);
                            return;
                        }
                        return;
                    }
                }
                break;
            default:
                super.onAnimationEnd(animator);
                jl3Var.A3 = null;
                jl3Var.T = 0;
                jl3Var.S = true;
                if (!jl3Var.O) {
                    i = 0;
                }
                jl3Var.D3 = pm.M(i + 48) - f;
                jl3Var.i0[0].setTranslationY(0.0f);
                int i3 = 0;
                while (true) {
                    il3[] il3VarArr2 = jl3Var.i0;
                    if (i3 < il3VarArr2.length) {
                        il3 il3Var2 = il3VarArr2[i3];
                        if (il3Var2 != null) {
                            il3Var2.a.requestLayout();
                        }
                        i3++;
                    } else {
                        jl3Var.I0.l(false, 1.0f);
                        jl3Var.fragmentView.requestLayout();
                        return;
                    }
                }
        }
    }
}
