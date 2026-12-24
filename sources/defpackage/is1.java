package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class is1 extends AnimatorListenerAdapter {
    public final xx1 a;
    public final boolean b;
    public final p5b c;
    public final boolean d;
    public final mx1 e;
    public final boolean f;
    public final yx1 h;

    public is1(yx1 yx1Var, xx1 xx1Var, boolean z, p5b p5bVar, boolean z2, mx1 mx1Var, boolean z3) {
        this.h = yx1Var;
        this.a = xx1Var;
        this.b = z;
        this.c = p5bVar;
        this.d = z2;
        this.e = mx1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        yx1 yx1Var = this.h;
        xx1[] xx1VarArr = yx1Var.V2;
        p5b[] p5bVarArr = yx1Var.W2;
        yg0[] yg0VarArr = yx1Var.U2;
        Object tag = yx1Var.Y2.getTag();
        NumberTextView numberTextView = yx1Var.Y2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int i7 = yx1Var.i7();
            yx1Var.Y2.a(Math.min(i7 - 1, Math.max(1, i7 - yx1Var.e5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        yx1Var.Y2.setTranslationY(0.0f);
        p5bVarArr[0].setTranslationX(0.0f);
        p5bVarArr[1].setTranslationX(0.0f);
        yx1Var.Y2.setTranslationX(yx1Var.Z2 + 0.0f);
        xx1 xx1Var = this.a;
        xx1Var.setTranslationY(0.0f);
        p5b p5bVar = this.c;
        if (!this.b) {
            xx1Var.setTranslationY(0.0f);
            p5bVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        mx1 mx1Var = this.e;
        if (!z) {
            mx1Var.setTranslationY(0.0f);
        }
        xx1VarArr[0].setTranslationX(0.0f);
        xx1VarArr[1].setTranslationX(0.0f);
        yg0VarArr[1].setAlpha(1.0f);
        yg0VarArr[1].setScaleX(1.0f);
        yg0VarArr[1].setScaleY(1.0f);
        yg0VarArr[0].setAlpha(1.0f);
        yg0VarArr[0].setScaleX(1.0f);
        yg0VarArr[0].setScaleY(1.0f);
        p5b p5bVar2 = p5bVarArr[0];
        p5bVarArr[1] = p5bVar2;
        p5bVarArr[0] = p5bVar;
        p5bVar2.setVisibility(4);
        mx1[] mx1VarArr = yx1Var.X2;
        mx1 mx1Var2 = mx1VarArr[0];
        mx1VarArr[1] = mx1Var2;
        mx1VarArr[0] = mx1Var;
        mx1Var2.setVisibility(4);
        xx1 xx1Var2 = xx1VarArr[0];
        if (xx1Var != xx1Var2) {
            xx1VarArr[1] = xx1Var2;
            xx1VarArr[0] = xx1Var;
            xx1Var2.setVisibility(4);
        }
        if (this.f) {
            yg0VarArr[1].setImageBitmap(null);
            yg0VarArr[1].setVisibility(4);
        }
        yg0 yg0Var = yg0VarArr[1];
        yg0 yg0Var2 = yg0VarArr[0];
        yg0VarArr[1] = yg0Var2;
        yg0VarArr[0] = yg0Var;
        yg0Var2.setAlpha(1.0f);
        yg0VarArr[1].setScaleX(1.0f);
        yg0VarArr[1].setScaleY(1.0f);
        yg0VarArr[1].setVisibility(4);
        yx1Var.a3[0] = null;
        yx1Var.T2 = false;
    }
}
