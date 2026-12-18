package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.NumberTextView;
public final class jr1 extends AnimatorListenerAdapter {
    public final yw1 a;
    public final boolean b;
    public final t3b c;
    public final boolean d;
    public final nw1 e;
    public final boolean f;
    public final zw1 h;

    public jr1(zw1 zw1Var, yw1 yw1Var, boolean z, t3b t3bVar, boolean z2, nw1 nw1Var, boolean z3) {
        this.h = zw1Var;
        this.a = yw1Var;
        this.b = z;
        this.c = t3bVar;
        this.d = z2;
        this.e = nw1Var;
        this.f = z3;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        zw1 zw1Var = this.h;
        yw1[] yw1VarArr = zw1Var.U2;
        t3b[] t3bVarArr = zw1Var.V2;
        xf0[] xf0VarArr = zw1Var.T2;
        Object tag = zw1Var.X2.getTag();
        NumberTextView numberTextView = zw1Var.X2;
        if (tag != null) {
            numberTextView.setVisibility(4);
            int h7 = zw1Var.h7();
            zw1Var.X2.a(Math.min(h7 - 1, Math.max(1, h7 - zw1Var.d5[0])), false);
        } else {
            numberTextView.setAlpha(1.0f);
        }
        zw1Var.X2.setTranslationY(0.0f);
        t3bVarArr[0].setTranslationX(0.0f);
        t3bVarArr[1].setTranslationX(0.0f);
        zw1Var.X2.setTranslationX(zw1Var.Y2 + 0.0f);
        yw1 yw1Var = this.a;
        yw1Var.setTranslationY(0.0f);
        t3b t3bVar = this.c;
        if (!this.b) {
            yw1Var.setTranslationY(0.0f);
            t3bVar.setTranslationY(0.0f);
        }
        boolean z = this.d;
        nw1 nw1Var = this.e;
        if (!z) {
            nw1Var.setTranslationY(0.0f);
        }
        yw1VarArr[0].setTranslationX(0.0f);
        yw1VarArr[1].setTranslationX(0.0f);
        xf0VarArr[1].setAlpha(1.0f);
        xf0VarArr[1].setScaleX(1.0f);
        xf0VarArr[1].setScaleY(1.0f);
        xf0VarArr[0].setAlpha(1.0f);
        xf0VarArr[0].setScaleX(1.0f);
        xf0VarArr[0].setScaleY(1.0f);
        t3b t3bVar2 = t3bVarArr[0];
        t3bVarArr[1] = t3bVar2;
        t3bVarArr[0] = t3bVar;
        t3bVar2.setVisibility(4);
        nw1[] nw1VarArr = zw1Var.W2;
        nw1 nw1Var2 = nw1VarArr[0];
        nw1VarArr[1] = nw1Var2;
        nw1VarArr[0] = nw1Var;
        nw1Var2.setVisibility(4);
        yw1 yw1Var2 = yw1VarArr[0];
        if (yw1Var != yw1Var2) {
            yw1VarArr[1] = yw1Var2;
            yw1VarArr[0] = yw1Var;
            yw1Var2.setVisibility(4);
        }
        if (this.f) {
            xf0VarArr[1].setImageBitmap(null);
            xf0VarArr[1].setVisibility(4);
        }
        xf0 xf0Var = xf0VarArr[1];
        xf0 xf0Var2 = xf0VarArr[0];
        xf0VarArr[1] = xf0Var2;
        xf0VarArr[0] = xf0Var;
        xf0Var2.setAlpha(1.0f);
        xf0VarArr[1].setScaleX(1.0f);
        xf0VarArr[1].setScaleY(1.0f);
        xf0VarArr[1].setVisibility(4);
        zw1Var.Z2[0] = null;
        zw1Var.S2 = false;
    }
}
