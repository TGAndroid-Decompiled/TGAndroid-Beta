package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class kq1 extends AnimatorListenerAdapter {
    public final yv1 a;
    public final boolean b;
    public final xxa c;
    public final boolean d;
    public final nv1 e;
    public final boolean f;
    public final zv1 h;

    public kq1(zv1 zv1Var, yv1 yv1Var, boolean z, xxa xxaVar, boolean z2, nv1 nv1Var, boolean z3) {
        this.h = zv1Var;
        this.a = yv1Var;
        this.b = z;
        this.c = xxaVar;
        this.d = z2;
        this.e = nv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zv1 zv1Var = this.h;
        yv1[] yv1VarArr = zv1Var.S2;
        xxa[] xxaVarArr = zv1Var.T2;
        mf0[] mf0VarArr = zv1Var.R2;
        Object tag = zv1Var.V2.getTag();
        NumberTextView numberTextView = zv1Var.V2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int a7 = zv1Var.a7();
            zv1Var.V2.a(Math.min(a7 - 1, Math.max(1, a7 - zv1Var.b5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        zv1Var.V2.setTranslationY(0.0f);
        xxaVarArr[0].setTranslationX(0.0f);
        xxaVarArr[1].setTranslationX(0.0f);
        zv1Var.V2.setTranslationX(zv1Var.W2 + 0.0f);
        yv1 yv1Var = this.a;
        yv1Var.setTranslationY(0.0f);
        xxa xxaVar = this.c;
        if (!this.b) {
            yv1Var.setTranslationY(0.0f);
            xxaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        nv1 nv1Var = this.e;
        if (!z) {
            nv1Var.setTranslationY(0.0f);
        }
        yv1VarArr[0].setTranslationX(0.0f);
        yv1VarArr[1].setTranslationX(0.0f);
        mf0VarArr[1].setAlpha(1.0f);
        mf0VarArr[1].setScaleX(1.0f);
        mf0VarArr[1].setScaleY(1.0f);
        mf0VarArr[0].setAlpha(1.0f);
        mf0VarArr[0].setScaleX(1.0f);
        mf0VarArr[0].setScaleY(1.0f);
        xxa xxaVar2 = xxaVarArr[0];
        xxaVarArr[1] = xxaVar2;
        xxaVarArr[0] = xxaVar;
        xxaVar2.setVisibility(4);
        nv1[] nv1VarArr = zv1Var.U2;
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
            mf0VarArr[1].setImageBitmap(null);
            mf0VarArr[1].setVisibility(4);
        }
        mf0 mf0Var = mf0VarArr[1];
        mf0 mf0Var2 = mf0VarArr[0];
        mf0VarArr[1] = mf0Var2;
        mf0VarArr[0] = mf0Var;
        mf0Var2.setAlpha(1.0f);
        mf0VarArr[1].setScaleX(1.0f);
        mf0VarArr[1].setScaleY(1.0f);
        mf0VarArr[1].setVisibility(4);
        zv1Var.X2[0] = null;
        zv1Var.Q2 = false;
    }
}
