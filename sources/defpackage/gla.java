package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class gla extends zma {
    public final eoa Q;

    public gla(eoa eoaVar, Context context) {
        super(context);
        this.Q = eoaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        zma zmaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        eoa eoaVar = this.Q;
        zma[] zmaVarArr = eoaVar.n0;
        if (zmaVarArr[0] == this) {
            float f2 = translationX - f;
            k15 k15Var = eoaVar.h2;
            if (k15Var != null) {
                float f3 = eoaVar.i2 + f2;
                eoaVar.i2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    eoaVar.i2 = f3 - i2;
                    k15Var.h(i2, 0);
                }
            }
        }
        if (eoaVar.j1 && (zmaVar = zmaVarArr[0]) == this) {
            float abs = Math.abs(zmaVar.getTranslationX()) / zmaVarArr[0].getMeasuredWidth();
            eoaVar.g1(abs, zmaVarArr[1].F);
            if (eoaVar.q()) {
                byte b = eoaVar.A0;
                if (b == 2) {
                    eoaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    eoaVar.r0 = abs;
                }
                eoaVar.K1(abs);
                float U = eoaVar.U(abs);
                eoaVar.s0 = U;
                ImageView imageView = eoaVar.u0;
                if (U != 0.0f && eoaVar.q() && !eoaVar.k0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                eoaVar.r0 = 0.0f;
            }
            eoaVar.G1(false);
        }
        eoaVar.C();
        bl3 bl3Var = eoaVar.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(eoaVar.O1);
        }
    }
}
