package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class dla extends wma {
    public final coa Q;

    public dla(coa coaVar, Context context) {
        super(context);
        this.Q = coaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        wma wmaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        coa coaVar = this.Q;
        wma[] wmaVarArr = coaVar.n0;
        if (wmaVarArr[0] == this) {
            float f2 = translationX - f;
            j15 j15Var = coaVar.h2;
            if (j15Var != null) {
                float f3 = coaVar.i2 + f2;
                coaVar.i2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    coaVar.i2 = f3 - i2;
                    j15Var.h(i2, 0);
                }
            }
        }
        if (coaVar.j1 && (wmaVar = wmaVarArr[0]) == this) {
            float abs = Math.abs(wmaVar.getTranslationX()) / wmaVarArr[0].getMeasuredWidth();
            coaVar.g1(abs, wmaVarArr[1].F);
            if (coaVar.q()) {
                byte b = coaVar.A0;
                if (b == 2) {
                    coaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    coaVar.r0 = abs;
                }
                coaVar.K1(abs);
                float U = coaVar.U(abs);
                coaVar.s0 = U;
                ImageView imageView = coaVar.u0;
                if (U != 0.0f && coaVar.q() && !coaVar.k0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                coaVar.r0 = 0.0f;
            }
            coaVar.G1(false);
        }
        coaVar.C();
        bl3 bl3Var = coaVar.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(coaVar.O1);
        }
    }
}
