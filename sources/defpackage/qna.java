package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class qna extends jpa {
    public final oqa Q;

    public qna(oqa oqaVar, Context context) {
        super(context);
        this.Q = oqaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        jpa jpaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        oqa oqaVar = this.Q;
        jpa[] jpaVarArr = oqaVar.n0;
        if (jpaVarArr[0] == this) {
            float f2 = translationX - f;
            t25 t25Var = oqaVar.m2;
            if (t25Var != null) {
                float f3 = oqaVar.n2 + f2;
                oqaVar.n2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    oqaVar.n2 = f3 - i2;
                    t25Var.h(i2, 0);
                }
            }
        }
        if (oqaVar.j1 && (jpaVar = jpaVarArr[0]) == this) {
            float abs = Math.abs(jpaVar.getTranslationX()) / jpaVarArr[0].getMeasuredWidth();
            oqaVar.k1(abs, jpaVarArr[1].F);
            if (oqaVar.r()) {
                byte b = oqaVar.A0;
                if (b == 2) {
                    oqaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    oqaVar.r0 = abs;
                }
                oqaVar.P1(abs);
                float W = oqaVar.W(abs);
                oqaVar.s0 = W;
                ImageView imageView = oqaVar.u0;
                if (W != 0.0f && oqaVar.r() && !oqaVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                oqaVar.r0 = 0.0f;
            }
            oqaVar.L1(false);
        }
        oqaVar.D();
        am3 am3Var = oqaVar.S0;
        if (am3Var != null) {
            am3Var.setTranslationY(oqaVar.Q1);
        }
    }
}
