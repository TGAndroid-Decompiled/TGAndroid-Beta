package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class gla extends zma {
    public final foa Q;

    public gla(foa foaVar, Context context) {
        super(context);
        this.Q = foaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        zma zmaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        foa foaVar = this.Q;
        zma[] zmaVarArr = foaVar.n0;
        if (zmaVarArr[0] == this) {
            float f2 = translationX - f;
            j15 j15Var = foaVar.h2;
            if (j15Var != null) {
                float f3 = foaVar.i2 + f2;
                foaVar.i2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    foaVar.i2 = f3 - i2;
                    j15Var.h(i2, 0);
                }
            }
        }
        if (foaVar.j1 && (zmaVar = zmaVarArr[0]) == this) {
            float abs = Math.abs(zmaVar.getTranslationX()) / zmaVarArr[0].getMeasuredWidth();
            foaVar.g1(abs, zmaVarArr[1].F);
            if (foaVar.q()) {
                byte b = foaVar.A0;
                if (b == 2) {
                    foaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    foaVar.r0 = abs;
                }
                foaVar.K1(abs);
                float U = foaVar.U(abs);
                foaVar.s0 = U;
                ImageView imageView = foaVar.u0;
                if (U != 0.0f && foaVar.q() && !foaVar.k0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                foaVar.r0 = 0.0f;
            }
            foaVar.G1(false);
        }
        foaVar.C();
        bl3 bl3Var = foaVar.S0;
        if (bl3Var != null) {
            bl3Var.setTranslationY(foaVar.O1);
        }
    }
}
