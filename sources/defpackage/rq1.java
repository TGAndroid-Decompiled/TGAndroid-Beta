package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class rq1 extends AnimatorListenerAdapter {
    public final xv1 a;
    public final boolean b;
    public final hua c;
    public final boolean d;
    public final ov1 e;
    public final boolean f;
    public final yv1 h;

    public rq1(yv1 yv1Var, xv1 xv1Var, boolean z, hua huaVar, boolean z2, ov1 ov1Var, boolean z3) {
        this.h = yv1Var;
        this.a = xv1Var;
        this.b = z;
        this.c = huaVar;
        this.d = z2;
        this.e = ov1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yv1 yv1Var = this.h;
        xv1[] xv1VarArr = yv1Var.V2;
        hua[] huaVarArr = yv1Var.W2;
        cg0[] cg0VarArr = yv1Var.U2;
        Object tag = yv1Var.Y2.getTag();
        NumberTextView numberTextView = yv1Var.Y2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int l7 = yv1Var.l7();
            yv1Var.Y2.a(Math.min(l7 - 1, Math.max(1, l7 - yv1Var.f5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        yv1Var.Y2.setTranslationY(0.0f);
        huaVarArr[0].setTranslationX(0.0f);
        huaVarArr[1].setTranslationX(0.0f);
        yv1Var.Y2.setTranslationX(yv1Var.Z2 + 0.0f);
        xv1 xv1Var = this.a;
        xv1Var.setTranslationY(0.0f);
        hua huaVar = this.c;
        if (!this.b) {
            xv1Var.setTranslationY(0.0f);
            huaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        ov1 ov1Var = this.e;
        if (!z) {
            ov1Var.setTranslationY(0.0f);
        }
        xv1VarArr[0].setTranslationX(0.0f);
        xv1VarArr[1].setTranslationX(0.0f);
        cg0VarArr[1].setAlpha(1.0f);
        cg0VarArr[1].setScaleX(1.0f);
        cg0VarArr[1].setScaleY(1.0f);
        cg0VarArr[0].setAlpha(1.0f);
        cg0VarArr[0].setScaleX(1.0f);
        cg0VarArr[0].setScaleY(1.0f);
        hua huaVar2 = huaVarArr[0];
        huaVarArr[1] = huaVar2;
        huaVarArr[0] = huaVar;
        huaVar2.setVisibility(4);
        ov1[] ov1VarArr = yv1Var.X2;
        ov1 ov1Var2 = ov1VarArr[0];
        ov1VarArr[1] = ov1Var2;
        ov1VarArr[0] = ov1Var;
        ov1Var2.setVisibility(4);
        xv1 xv1Var2 = xv1VarArr[0];
        if (xv1Var != xv1Var2) {
            xv1VarArr[1] = xv1Var2;
            xv1VarArr[0] = xv1Var;
            xv1Var2.setVisibility(4);
        }
        if (this.f) {
            cg0VarArr[1].setImageBitmap(null);
            cg0VarArr[1].setVisibility(4);
        }
        cg0 cg0Var = cg0VarArr[1];
        cg0 cg0Var2 = cg0VarArr[0];
        cg0VarArr[1] = cg0Var2;
        cg0VarArr[0] = cg0Var;
        cg0Var2.setAlpha(1.0f);
        cg0VarArr[1].setScaleX(1.0f);
        cg0VarArr[1].setScaleY(1.0f);
        cg0VarArr[1].setVisibility(4);
        yv1Var.a3[0] = null;
        yv1Var.T2 = false;
    }
}
