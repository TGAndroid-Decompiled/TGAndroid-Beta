package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class qpa extends kra {
    public final qsa Q;

    public qpa(qsa qsaVar, Context context) {
        super(context);
        this.Q = qsaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        kra kraVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        qsa qsaVar = this.Q;
        kra[] kraVarArr = qsaVar.n0;
        if (kraVarArr[0] == this) {
            float f2 = translationX - f;
            l45 l45Var = qsaVar.m2;
            if (l45Var != null) {
                float f3 = qsaVar.n2 + f2;
                qsaVar.n2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    qsaVar.n2 = f3 - i2;
                    l45Var.h(i2, 0);
                }
            }
        }
        if (qsaVar.j1 && (kraVar = kraVarArr[0]) == this) {
            float abs = Math.abs(kraVar.getTranslationX()) / kraVarArr[0].getMeasuredWidth();
            qsaVar.k1(abs, kraVarArr[1].F);
            if (qsaVar.s()) {
                byte b = qsaVar.A0;
                if (b == 2) {
                    qsaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    qsaVar.r0 = abs;
                }
                qsaVar.P1(abs);
                float W = qsaVar.W(abs);
                qsaVar.s0 = W;
                ImageView imageView = qsaVar.u0;
                if (W != 0.0f && qsaVar.s() && !qsaVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                qsaVar.r0 = 0.0f;
            }
            qsaVar.L1(false);
        }
        qsaVar.D();
        rm3 rm3Var = qsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(qsaVar.Q1);
        }
    }
}
