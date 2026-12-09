package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class qq1 extends AnimatorListenerAdapter {
    public final jw1 a;
    public final boolean b;
    public final qua c;
    public final boolean d;
    public final yv1 e;
    public final boolean f;
    public final kw1 h;

    public qq1(kw1 kw1Var, jw1 jw1Var, boolean z, qua quaVar, boolean z2, yv1 yv1Var, boolean z3) {
        this.h = kw1Var;
        this.a = jw1Var;
        this.b = z;
        this.c = quaVar;
        this.d = z2;
        this.e = yv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        kw1 kw1Var = this.h;
        jw1[] jw1VarArr = kw1Var.R2;
        qua[] quaVarArr = kw1Var.S2;
        lf0[] lf0VarArr = kw1Var.Q2;
        Object tag = kw1Var.U2.getTag();
        NumberTextView numberTextView = kw1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int b7 = kw1Var.b7();
            kw1Var.U2.a(Math.min(b7 - 1, Math.max(1, b7 - kw1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        kw1Var.U2.setTranslationY(0.0f);
        quaVarArr[0].setTranslationX(0.0f);
        quaVarArr[1].setTranslationX(0.0f);
        kw1Var.U2.setTranslationX(kw1Var.V2 + 0.0f);
        jw1 jw1Var = this.a;
        jw1Var.setTranslationY(0.0f);
        qua quaVar = this.c;
        if (!this.b) {
            jw1Var.setTranslationY(0.0f);
            quaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        yv1 yv1Var = this.e;
        if (!z) {
            yv1Var.setTranslationY(0.0f);
        }
        jw1VarArr[0].setTranslationX(0.0f);
        jw1VarArr[1].setTranslationX(0.0f);
        lf0VarArr[1].setAlpha(1.0f);
        lf0VarArr[1].setScaleX(1.0f);
        lf0VarArr[1].setScaleY(1.0f);
        lf0VarArr[0].setAlpha(1.0f);
        lf0VarArr[0].setScaleX(1.0f);
        lf0VarArr[0].setScaleY(1.0f);
        qua quaVar2 = quaVarArr[0];
        quaVarArr[1] = quaVar2;
        quaVarArr[0] = quaVar;
        quaVar2.setVisibility(4);
        yv1[] yv1VarArr = kw1Var.T2;
        yv1 yv1Var2 = yv1VarArr[0];
        yv1VarArr[1] = yv1Var2;
        yv1VarArr[0] = yv1Var;
        yv1Var2.setVisibility(4);
        jw1 jw1Var2 = jw1VarArr[0];
        if (jw1Var != jw1Var2) {
            jw1VarArr[1] = jw1Var2;
            jw1VarArr[0] = jw1Var;
            jw1Var2.setVisibility(4);
        }
        if (this.f) {
            lf0VarArr[1].setImageBitmap(null);
            lf0VarArr[1].setVisibility(4);
        }
        lf0 lf0Var = lf0VarArr[1];
        lf0 lf0Var2 = lf0VarArr[0];
        lf0VarArr[1] = lf0Var2;
        lf0VarArr[0] = lf0Var;
        lf0Var2.setAlpha(1.0f);
        lf0VarArr[1].setScaleX(1.0f);
        lf0VarArr[1].setScaleY(1.0f);
        lf0VarArr[1].setVisibility(4);
        kw1Var.W2[0] = null;
        kw1Var.P2 = false;
    }
}
