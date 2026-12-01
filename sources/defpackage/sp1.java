package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class sp1 extends AnimatorListenerAdapter {
    public final nv1 a;
    public final boolean b;
    public final era c;
    public final boolean d;
    public final cv1 e;
    public final boolean f;
    public final ov1 h;

    public sp1(ov1 ov1Var, nv1 nv1Var, boolean z, era eraVar, boolean z2, cv1 cv1Var, boolean z3) {
        this.h = ov1Var;
        this.a = nv1Var;
        this.b = z;
        this.c = eraVar;
        this.d = z2;
        this.e = cv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        ov1 ov1Var = this.h;
        nv1[] nv1VarArr = ov1Var.R2;
        era[] eraVarArr = ov1Var.S2;
        ne0[] ne0VarArr = ov1Var.Q2;
        Object tag = ov1Var.U2.getTag();
        NumberTextView numberTextView = ov1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int b7 = ov1Var.b7();
            ov1Var.U2.a(Math.min(b7 - 1, Math.max(1, b7 - ov1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        ov1Var.U2.setTranslationY(0.0f);
        eraVarArr[0].setTranslationX(0.0f);
        eraVarArr[1].setTranslationX(0.0f);
        ov1Var.U2.setTranslationX(ov1Var.V2 + 0.0f);
        nv1 nv1Var = this.a;
        nv1Var.setTranslationY(0.0f);
        era eraVar = this.c;
        if (!this.b) {
            nv1Var.setTranslationY(0.0f);
            eraVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        cv1 cv1Var = this.e;
        if (!z) {
            cv1Var.setTranslationY(0.0f);
        }
        nv1VarArr[0].setTranslationX(0.0f);
        nv1VarArr[1].setTranslationX(0.0f);
        ne0VarArr[1].setAlpha(1.0f);
        ne0VarArr[1].setScaleX(1.0f);
        ne0VarArr[1].setScaleY(1.0f);
        ne0VarArr[0].setAlpha(1.0f);
        ne0VarArr[0].setScaleX(1.0f);
        ne0VarArr[0].setScaleY(1.0f);
        era eraVar2 = eraVarArr[0];
        eraVarArr[1] = eraVar2;
        eraVarArr[0] = eraVar;
        eraVar2.setVisibility(4);
        cv1[] cv1VarArr = ov1Var.T2;
        cv1 cv1Var2 = cv1VarArr[0];
        cv1VarArr[1] = cv1Var2;
        cv1VarArr[0] = cv1Var;
        cv1Var2.setVisibility(4);
        nv1 nv1Var2 = nv1VarArr[0];
        if (nv1Var != nv1Var2) {
            nv1VarArr[1] = nv1Var2;
            nv1VarArr[0] = nv1Var;
            nv1Var2.setVisibility(4);
        }
        if (this.f) {
            ne0VarArr[1].setImageBitmap(null);
            ne0VarArr[1].setVisibility(4);
        }
        ne0 ne0Var = ne0VarArr[1];
        ne0 ne0Var2 = ne0VarArr[0];
        ne0VarArr[1] = ne0Var2;
        ne0VarArr[0] = ne0Var;
        ne0Var2.setAlpha(1.0f);
        ne0VarArr[1].setScaleX(1.0f);
        ne0VarArr[1].setScaleY(1.0f);
        ne0VarArr[1].setVisibility(4);
        ov1Var.W2[0] = null;
        ov1Var.P2 = false;
    }
}
