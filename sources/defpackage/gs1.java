package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class gs1 extends AnimatorListenerAdapter {
    public final vx1 a;
    public final boolean b;
    public final q4b c;
    public final boolean d;
    public final kx1 e;
    public final boolean f;
    public final wx1 h;

    public gs1(wx1 wx1Var, vx1 vx1Var, boolean z, q4b q4bVar, boolean z2, kx1 kx1Var, boolean z3) {
        this.h = wx1Var;
        this.a = vx1Var;
        this.b = z;
        this.c = q4bVar;
        this.d = z2;
        this.e = kx1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        wx1 wx1Var = this.h;
        vx1[] vx1VarArr = wx1Var.V2;
        q4b[] q4bVarArr = wx1Var.W2;
        yg0[] yg0VarArr = wx1Var.U2;
        Object tag = wx1Var.Y2.getTag();
        NumberTextView numberTextView = wx1Var.Y2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int i7 = wx1Var.i7();
            wx1Var.Y2.a(Math.min(i7 - 1, Math.max(1, i7 - wx1Var.e5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        wx1Var.Y2.setTranslationY(0.0f);
        q4bVarArr[0].setTranslationX(0.0f);
        q4bVarArr[1].setTranslationX(0.0f);
        wx1Var.Y2.setTranslationX(wx1Var.Z2 + 0.0f);
        vx1 vx1Var = this.a;
        vx1Var.setTranslationY(0.0f);
        q4b q4bVar = this.c;
        if (!this.b) {
            vx1Var.setTranslationY(0.0f);
            q4bVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        kx1 kx1Var = this.e;
        if (!z) {
            kx1Var.setTranslationY(0.0f);
        }
        vx1VarArr[0].setTranslationX(0.0f);
        vx1VarArr[1].setTranslationX(0.0f);
        yg0VarArr[1].setAlpha(1.0f);
        yg0VarArr[1].setScaleX(1.0f);
        yg0VarArr[1].setScaleY(1.0f);
        yg0VarArr[0].setAlpha(1.0f);
        yg0VarArr[0].setScaleX(1.0f);
        yg0VarArr[0].setScaleY(1.0f);
        q4b q4bVar2 = q4bVarArr[0];
        q4bVarArr[1] = q4bVar2;
        q4bVarArr[0] = q4bVar;
        q4bVar2.setVisibility(4);
        kx1[] kx1VarArr = wx1Var.X2;
        kx1 kx1Var2 = kx1VarArr[0];
        kx1VarArr[1] = kx1Var2;
        kx1VarArr[0] = kx1Var;
        kx1Var2.setVisibility(4);
        vx1 vx1Var2 = vx1VarArr[0];
        if (vx1Var != vx1Var2) {
            vx1VarArr[1] = vx1Var2;
            vx1VarArr[0] = vx1Var;
            vx1Var2.setVisibility(4);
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
        wx1Var.a3[0] = null;
        wx1Var.T2 = false;
    }
}
