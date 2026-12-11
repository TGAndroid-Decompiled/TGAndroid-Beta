package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class oq1 extends AnimatorListenerAdapter {
    public final gw1 a;
    public final boolean b;
    public final kua c;
    public final boolean d;
    public final vv1 e;
    public final boolean f;
    public final hw1 h;

    public oq1(hw1 hw1Var, gw1 gw1Var, boolean z, kua kuaVar, boolean z2, vv1 vv1Var, boolean z3) {
        this.h = hw1Var;
        this.a = gw1Var;
        this.b = z;
        this.c = kuaVar;
        this.d = z2;
        this.e = vv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        hw1 hw1Var = this.h;
        gw1[] gw1VarArr = hw1Var.R2;
        kua[] kuaVarArr = hw1Var.S2;
        lf0[] lf0VarArr = hw1Var.Q2;
        Object tag = hw1Var.U2.getTag();
        NumberTextView numberTextView = hw1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int c7 = hw1Var.c7();
            hw1Var.U2.a(Math.min(c7 - 1, Math.max(1, c7 - hw1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        hw1Var.U2.setTranslationY(0.0f);
        kuaVarArr[0].setTranslationX(0.0f);
        kuaVarArr[1].setTranslationX(0.0f);
        hw1Var.U2.setTranslationX(hw1Var.V2 + 0.0f);
        gw1 gw1Var = this.a;
        gw1Var.setTranslationY(0.0f);
        kua kuaVar = this.c;
        if (!this.b) {
            gw1Var.setTranslationY(0.0f);
            kuaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        vv1 vv1Var = this.e;
        if (!z) {
            vv1Var.setTranslationY(0.0f);
        }
        gw1VarArr[0].setTranslationX(0.0f);
        gw1VarArr[1].setTranslationX(0.0f);
        lf0VarArr[1].setAlpha(1.0f);
        lf0VarArr[1].setScaleX(1.0f);
        lf0VarArr[1].setScaleY(1.0f);
        lf0VarArr[0].setAlpha(1.0f);
        lf0VarArr[0].setScaleX(1.0f);
        lf0VarArr[0].setScaleY(1.0f);
        kua kuaVar2 = kuaVarArr[0];
        kuaVarArr[1] = kuaVar2;
        kuaVarArr[0] = kuaVar;
        kuaVar2.setVisibility(4);
        vv1[] vv1VarArr = hw1Var.T2;
        vv1 vv1Var2 = vv1VarArr[0];
        vv1VarArr[1] = vv1Var2;
        vv1VarArr[0] = vv1Var;
        vv1Var2.setVisibility(4);
        gw1 gw1Var2 = gw1VarArr[0];
        if (gw1Var != gw1Var2) {
            gw1VarArr[1] = gw1Var2;
            gw1VarArr[0] = gw1Var;
            gw1Var2.setVisibility(4);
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
        hw1Var.W2[0] = null;
        hw1Var.P2 = false;
    }
}
