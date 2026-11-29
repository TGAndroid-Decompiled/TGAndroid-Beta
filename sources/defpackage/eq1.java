package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class eq1 extends AnimatorListenerAdapter {
    public final yv1 a;
    public final boolean b;
    public final yoa c;
    public final boolean d;
    public final nv1 e;
    public final boolean f;
    public final zv1 h;

    public eq1(zv1 zv1Var, yv1 yv1Var, boolean z, yoa yoaVar, boolean z2, nv1 nv1Var, boolean z3) {
        this.h = zv1Var;
        this.a = yv1Var;
        this.b = z;
        this.c = yoaVar;
        this.d = z2;
        this.e = nv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zv1 zv1Var = this.h;
        yv1[] yv1VarArr = zv1Var.R2;
        yoa[] yoaVarArr = zv1Var.S2;
        df0[] df0VarArr = zv1Var.Q2;
        Object tag = zv1Var.U2.getTag();
        NumberTextView numberTextView = zv1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int c7 = zv1Var.c7();
            zv1Var.U2.a(Math.min(c7 - 1, Math.max(1, c7 - zv1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        zv1Var.U2.setTranslationY(0.0f);
        yoaVarArr[0].setTranslationX(0.0f);
        yoaVarArr[1].setTranslationX(0.0f);
        zv1Var.U2.setTranslationX(zv1Var.V2 + 0.0f);
        yv1 yv1Var = this.a;
        yv1Var.setTranslationY(0.0f);
        yoa yoaVar = this.c;
        if (!this.b) {
            yv1Var.setTranslationY(0.0f);
            yoaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        nv1 nv1Var = this.e;
        if (!z) {
            nv1Var.setTranslationY(0.0f);
        }
        yv1VarArr[0].setTranslationX(0.0f);
        yv1VarArr[1].setTranslationX(0.0f);
        df0VarArr[1].setAlpha(1.0f);
        df0VarArr[1].setScaleX(1.0f);
        df0VarArr[1].setScaleY(1.0f);
        df0VarArr[0].setAlpha(1.0f);
        df0VarArr[0].setScaleX(1.0f);
        df0VarArr[0].setScaleY(1.0f);
        yoa yoaVar2 = yoaVarArr[0];
        yoaVarArr[1] = yoaVar2;
        yoaVarArr[0] = yoaVar;
        yoaVar2.setVisibility(4);
        nv1[] nv1VarArr = zv1Var.T2;
        nv1 nv1Var2 = nv1VarArr[0];
        nv1VarArr[1] = nv1Var2;
        nv1VarArr[0] = nv1Var;
        nv1Var2.setVisibility(4);
        yv1 yv1Var2 = yv1VarArr[0];
        if (yv1Var != yv1Var2) {
            yv1VarArr[1] = yv1Var2;
            yv1VarArr[0] = yv1Var;
            yv1Var2.setVisibility(4);
        }
        if (this.f) {
            df0VarArr[1].setImageBitmap(null);
            df0VarArr[1].setVisibility(4);
        }
        df0 df0Var = df0VarArr[1];
        df0 df0Var2 = df0VarArr[0];
        df0VarArr[1] = df0Var2;
        df0VarArr[0] = df0Var;
        df0Var2.setAlpha(1.0f);
        df0VarArr[1].setScaleX(1.0f);
        df0VarArr[1].setScaleY(1.0f);
        df0VarArr[1].setVisibility(4);
        zv1Var.W2[0] = null;
        zv1Var.P2 = false;
    }
}
