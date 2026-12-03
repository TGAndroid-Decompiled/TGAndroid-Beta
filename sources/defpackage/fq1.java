package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class fq1 extends AnimatorListenerAdapter {
    public final aw1 a;
    public final boolean b;
    public final tra c;
    public final boolean d;
    public final pv1 e;
    public final boolean f;
    public final bw1 h;

    public fq1(bw1 bw1Var, aw1 aw1Var, boolean z, tra traVar, boolean z2, pv1 pv1Var, boolean z3) {
        this.h = bw1Var;
        this.a = aw1Var;
        this.b = z;
        this.c = traVar;
        this.d = z2;
        this.e = pv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        bw1 bw1Var = this.h;
        aw1[] aw1VarArr = bw1Var.R2;
        tra[] traVarArr = bw1Var.S2;
        af0[] af0VarArr = bw1Var.Q2;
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
        traVarArr[0].setTranslationX(0.0f);
        traVarArr[1].setTranslationX(0.0f);
        bw1Var.U2.setTranslationX(bw1Var.V2 + 0.0f);
        aw1 aw1Var = this.a;
        aw1Var.setTranslationY(0.0f);
        tra traVar = this.c;
        if (!this.b) {
            aw1Var.setTranslationY(0.0f);
            traVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        pv1 pv1Var = this.e;
        if (!z) {
            pv1Var.setTranslationY(0.0f);
        }
        aw1VarArr[0].setTranslationX(0.0f);
        aw1VarArr[1].setTranslationX(0.0f);
        af0VarArr[1].setAlpha(1.0f);
        af0VarArr[1].setScaleX(1.0f);
        af0VarArr[1].setScaleY(1.0f);
        af0VarArr[0].setAlpha(1.0f);
        af0VarArr[0].setScaleX(1.0f);
        af0VarArr[0].setScaleY(1.0f);
        tra traVar2 = traVarArr[0];
        traVarArr[1] = traVar2;
        traVarArr[0] = traVar;
        traVar2.setVisibility(4);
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
            af0VarArr[1].setImageBitmap(null);
            af0VarArr[1].setVisibility(4);
        }
        af0 af0Var = af0VarArr[1];
        af0 af0Var2 = af0VarArr[0];
        af0VarArr[1] = af0Var2;
        af0VarArr[0] = af0Var;
        af0Var2.setAlpha(1.0f);
        af0VarArr[1].setScaleX(1.0f);
        af0VarArr[1].setScaleY(1.0f);
        af0VarArr[1].setVisibility(4);
        bw1Var.W2[0] = null;
        bw1Var.P2 = false;
    }
}
