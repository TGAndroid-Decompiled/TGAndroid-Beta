package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class gp1 extends AnimatorListenerAdapter {
    public final bv1 a;
    public final boolean b;
    public final xpa c;
    public final boolean d;
    public final qu1 e;
    public final boolean f;
    public final cv1 h;

    public gp1(cv1 cv1Var, bv1 bv1Var, boolean z, xpa xpaVar, boolean z2, qu1 qu1Var, boolean z3) {
        this.h = cv1Var;
        this.a = bv1Var;
        this.b = z;
        this.c = xpaVar;
        this.d = z2;
        this.e = qu1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        cv1 cv1Var = this.h;
        bv1[] bv1VarArr = cv1Var.R2;
        xpa[] xpaVarArr = cv1Var.S2;
        de0[] de0VarArr = cv1Var.Q2;
        Object tag = cv1Var.U2.getTag();
        NumberTextView numberTextView = cv1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int a7 = cv1Var.a7();
            cv1Var.U2.a(Math.min(a7 - 1, Math.max(1, a7 - cv1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        cv1Var.U2.setTranslationY(0.0f);
        xpaVarArr[0].setTranslationX(0.0f);
        xpaVarArr[1].setTranslationX(0.0f);
        cv1Var.U2.setTranslationX(cv1Var.V2 + 0.0f);
        bv1 bv1Var = this.a;
        bv1Var.setTranslationY(0.0f);
        xpa xpaVar = this.c;
        if (!this.b) {
            bv1Var.setTranslationY(0.0f);
            xpaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        qu1 qu1Var = this.e;
        if (!z) {
            qu1Var.setTranslationY(0.0f);
        }
        bv1VarArr[0].setTranslationX(0.0f);
        bv1VarArr[1].setTranslationX(0.0f);
        de0VarArr[1].setAlpha(1.0f);
        de0VarArr[1].setScaleX(1.0f);
        de0VarArr[1].setScaleY(1.0f);
        de0VarArr[0].setAlpha(1.0f);
        de0VarArr[0].setScaleX(1.0f);
        de0VarArr[0].setScaleY(1.0f);
        xpa xpaVar2 = xpaVarArr[0];
        xpaVarArr[1] = xpaVar2;
        xpaVarArr[0] = xpaVar;
        xpaVar2.setVisibility(4);
        qu1[] qu1VarArr = cv1Var.T2;
        qu1 qu1Var2 = qu1VarArr[0];
        qu1VarArr[1] = qu1Var2;
        qu1VarArr[0] = qu1Var;
        qu1Var2.setVisibility(4);
        bv1 bv1Var2 = bv1VarArr[0];
        if (bv1Var != bv1Var2) {
            bv1VarArr[1] = bv1Var2;
            bv1VarArr[0] = bv1Var;
            bv1Var2.setVisibility(4);
        }
        if (this.f) {
            de0VarArr[1].setImageBitmap(null);
            de0VarArr[1].setVisibility(4);
        }
        de0 de0Var = de0VarArr[1];
        de0 de0Var2 = de0VarArr[0];
        de0VarArr[1] = de0Var2;
        de0VarArr[0] = de0Var;
        de0Var2.setAlpha(1.0f);
        de0VarArr[1].setScaleX(1.0f);
        de0VarArr[1].setScaleY(1.0f);
        de0VarArr[1].setVisibility(4);
        cv1Var.W2[0] = null;
        cv1Var.P2 = false;
    }
}
