package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class fq1 extends AnimatorListenerAdapter {
    public final aw1 a;
    public final boolean b;
    public final gta c;
    public final boolean d;
    public final pv1 e;
    public final boolean f;
    public final bw1 h;

    public fq1(bw1 bw1Var, aw1 aw1Var, boolean z, gta gtaVar, boolean z2, pv1 pv1Var, boolean z3) {
        this.h = bw1Var;
        this.a = aw1Var;
        this.b = z;
        this.c = gtaVar;
        this.d = z2;
        this.e = pv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bw1 bw1Var = this.h;
        aw1[] aw1VarArr = bw1Var.R2;
        gta[] gtaVarArr = bw1Var.S2;
        bf0[] bf0VarArr = bw1Var.Q2;
        Object tag = bw1Var.U2.getTag();
        NumberTextView numberTextView = bw1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int b7 = bw1Var.b7();
            bw1Var.U2.a(Math.min(b7 - 1, Math.max(1, b7 - bw1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        bw1Var.U2.setTranslationY(0.0f);
        gtaVarArr[0].setTranslationX(0.0f);
        gtaVarArr[1].setTranslationX(0.0f);
        bw1Var.U2.setTranslationX(bw1Var.V2 + 0.0f);
        aw1 aw1Var = this.a;
        aw1Var.setTranslationY(0.0f);
        gta gtaVar = this.c;
        if (!this.b) {
            aw1Var.setTranslationY(0.0f);
            gtaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        pv1 pv1Var = this.e;
        if (!z) {
            pv1Var.setTranslationY(0.0f);
        }
        aw1VarArr[0].setTranslationX(0.0f);
        aw1VarArr[1].setTranslationX(0.0f);
        bf0VarArr[1].setAlpha(1.0f);
        bf0VarArr[1].setScaleX(1.0f);
        bf0VarArr[1].setScaleY(1.0f);
        bf0VarArr[0].setAlpha(1.0f);
        bf0VarArr[0].setScaleX(1.0f);
        bf0VarArr[0].setScaleY(1.0f);
        gta gtaVar2 = gtaVarArr[0];
        gtaVarArr[1] = gtaVar2;
        gtaVarArr[0] = gtaVar;
        gtaVar2.setVisibility(4);
        pv1[] pv1VarArr = bw1Var.T2;
        pv1 pv1Var2 = pv1VarArr[0];
        pv1VarArr[1] = pv1Var2;
        pv1VarArr[0] = pv1Var;
        pv1Var2.setVisibility(4);
        aw1 aw1Var2 = aw1VarArr[0];
        if (aw1Var != aw1Var2) {
            aw1VarArr[1] = aw1Var2;
            aw1VarArr[0] = aw1Var;
            aw1Var2.setVisibility(4);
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
        bw1Var.W2[0] = null;
        bw1Var.P2 = false;
    }
}
