package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class gq1 extends AnimatorListenerAdapter {
    public final bw1 a;
    public final boolean b;
    public final ura c;
    public final boolean d;
    public final qv1 e;
    public final boolean f;
    public final cw1 h;

    public gq1(cw1 cw1Var, bw1 bw1Var, boolean z, ura uraVar, boolean z2, qv1 qv1Var, boolean z3) {
        this.h = cw1Var;
        this.a = bw1Var;
        this.b = z;
        this.c = uraVar;
        this.d = z2;
        this.e = qv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        cw1 cw1Var = this.h;
        bw1[] bw1VarArr = cw1Var.R2;
        ura[] uraVarArr = cw1Var.S2;
        bf0[] bf0VarArr = cw1Var.Q2;
        Object tag = cw1Var.U2.getTag();
        NumberTextView numberTextView = cw1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int b7 = cw1Var.b7();
            cw1Var.U2.a(Math.min(b7 - 1, Math.max(1, b7 - cw1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        cw1Var.U2.setTranslationY(0.0f);
        uraVarArr[0].setTranslationX(0.0f);
        uraVarArr[1].setTranslationX(0.0f);
        cw1Var.U2.setTranslationX(cw1Var.V2 + 0.0f);
        bw1 bw1Var = this.a;
        bw1Var.setTranslationY(0.0f);
        ura uraVar = this.c;
        if (!this.b) {
            bw1Var.setTranslationY(0.0f);
            uraVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        qv1 qv1Var = this.e;
        if (!z) {
            qv1Var.setTranslationY(0.0f);
        }
        bw1VarArr[0].setTranslationX(0.0f);
        bw1VarArr[1].setTranslationX(0.0f);
        bf0VarArr[1].setAlpha(1.0f);
        bf0VarArr[1].setScaleX(1.0f);
        bf0VarArr[1].setScaleY(1.0f);
        bf0VarArr[0].setAlpha(1.0f);
        bf0VarArr[0].setScaleX(1.0f);
        bf0VarArr[0].setScaleY(1.0f);
        ura uraVar2 = uraVarArr[0];
        uraVarArr[1] = uraVar2;
        uraVarArr[0] = uraVar;
        uraVar2.setVisibility(4);
        qv1[] qv1VarArr = cw1Var.T2;
        qv1 qv1Var2 = qv1VarArr[0];
        qv1VarArr[1] = qv1Var2;
        qv1VarArr[0] = qv1Var;
        qv1Var2.setVisibility(4);
        bw1 bw1Var2 = bw1VarArr[0];
        if (bw1Var != bw1Var2) {
            bw1VarArr[1] = bw1Var2;
            bw1VarArr[0] = bw1Var;
            bw1Var2.setVisibility(4);
        }
        if (this.f) {
            bf0VarArr[1].setImageBitmap(null);
            bf0VarArr[1].setVisibility(4);
        }
        bf0 bf0Var = bf0VarArr[1];
        bf0 bf0Var2 = bf0VarArr[0];
        bf0VarArr[1] = bf0Var2;
        bf0VarArr[0] = bf0Var;
        bf0Var2.setAlpha(1.0f);
        bf0VarArr[1].setScaleX(1.0f);
        bf0VarArr[1].setScaleY(1.0f);
        bf0VarArr[1].setVisibility(4);
        cw1Var.W2[0] = null;
        cw1Var.P2 = false;
    }
}
