package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class vla extends ona {
    public final uoa Q;

    public vla(uoa uoaVar, Context context) {
        super(context);
        this.Q = uoaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        ona onaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        uoa uoaVar = this.Q;
        ona[] onaVarArr = uoaVar.n0;
        if (onaVarArr[0] == this) {
            float f2 = translationX - f;
            e25 e25Var = uoaVar.h2;
            if (e25Var != null) {
                float f3 = uoaVar.i2 + f2;
                uoaVar.i2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    uoaVar.i2 = f3 - i2;
                    e25Var.h(i2, 0);
                }
            }
        }
        if (uoaVar.j1 && (onaVar = onaVarArr[0]) == this) {
            float abs = Math.abs(onaVar.getTranslationX()) / onaVarArr[0].getMeasuredWidth();
            uoaVar.g1(abs, onaVarArr[1].F);
            if (uoaVar.q()) {
                byte b = uoaVar.A0;
                if (b == 2) {
                    uoaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    uoaVar.r0 = abs;
                }
                uoaVar.K1(abs);
                float U = uoaVar.U(abs);
                uoaVar.s0 = U;
                ImageView imageView = uoaVar.u0;
                if (U != 0.0f && uoaVar.q() && !uoaVar.k0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                uoaVar.r0 = 0.0f;
            }
            uoaVar.G1(false);
        }
        uoaVar.C();
        ul3 ul3Var = uoaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(uoaVar.O1);
        }
    }
}
