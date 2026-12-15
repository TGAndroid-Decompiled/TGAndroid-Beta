package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class mq1 extends AnimatorListenerAdapter {
    public final fw1 a;
    public final boolean b;
    public final sva c;
    public final boolean d;
    public final uv1 e;
    public final boolean f;
    public final gw1 h;

    public mq1(gw1 gw1Var, fw1 fw1Var, boolean z, sva svaVar, boolean z2, uv1 uv1Var, boolean z3) {
        this.h = gw1Var;
        this.a = fw1Var;
        this.b = z;
        this.c = svaVar;
        this.d = z2;
        this.e = uv1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        gw1 gw1Var = this.h;
        fw1[] fw1VarArr = gw1Var.R2;
        sva[] svaVarArr = gw1Var.S2;
        mf0[] mf0VarArr = gw1Var.Q2;
        Object tag = gw1Var.U2.getTag();
        NumberTextView numberTextView = gw1Var.U2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int a7 = gw1Var.a7();
            gw1Var.U2.a(Math.min(a7 - 1, Math.max(1, a7 - gw1Var.a5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        gw1Var.U2.setTranslationY(0.0f);
        svaVarArr[0].setTranslationX(0.0f);
        svaVarArr[1].setTranslationX(0.0f);
        gw1Var.U2.setTranslationX(gw1Var.V2 + 0.0f);
        fw1 fw1Var = this.a;
        fw1Var.setTranslationY(0.0f);
        sva svaVar = this.c;
        if (!this.b) {
            fw1Var.setTranslationY(0.0f);
            svaVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        uv1 uv1Var = this.e;
        if (!z) {
            uv1Var.setTranslationY(0.0f);
        }
        fw1VarArr[0].setTranslationX(0.0f);
        fw1VarArr[1].setTranslationX(0.0f);
        mf0VarArr[1].setAlpha(1.0f);
        mf0VarArr[1].setScaleX(1.0f);
        mf0VarArr[1].setScaleY(1.0f);
        mf0VarArr[0].setAlpha(1.0f);
        mf0VarArr[0].setScaleX(1.0f);
        mf0VarArr[0].setScaleY(1.0f);
        sva svaVar2 = svaVarArr[0];
        svaVarArr[1] = svaVar2;
        svaVarArr[0] = svaVar;
        svaVar2.setVisibility(4);
        uv1[] uv1VarArr = gw1Var.T2;
        uv1 uv1Var2 = uv1VarArr[0];
        uv1VarArr[1] = uv1Var2;
        uv1VarArr[0] = uv1Var;
        uv1Var2.setVisibility(4);
        fw1 fw1Var2 = fw1VarArr[0];
        if (fw1Var != fw1Var2) {
            fw1VarArr[1] = fw1Var2;
            fw1VarArr[0] = fw1Var;
            fw1Var2.setVisibility(4);
        }
        if (this.f) {
            mf0VarArr[1].setImageBitmap(null);
            mf0VarArr[1].setVisibility(4);
        }
        mf0 mf0Var = mf0VarArr[1];
        mf0 mf0Var2 = mf0VarArr[0];
        mf0VarArr[1] = mf0Var2;
        mf0VarArr[0] = mf0Var;
        mf0Var2.setAlpha(1.0f);
        mf0VarArr[1].setScaleX(1.0f);
        mf0VarArr[1].setScaleY(1.0f);
        mf0VarArr[1].setVisibility(4);
        gw1Var.W2[0] = null;
        gw1Var.P2 = false;
    }
}
