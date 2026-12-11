package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class eoa extends ypa {
    public final era Q;

    public eoa(era eraVar, Context context) {
        super(context);
        this.Q = eraVar;
    }

    @Override
    public final void setTranslationX(float f) {
        ypa ypaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        era eraVar = this.Q;
        ypa[] ypaVarArr = eraVar.n0;
        if (ypaVarArr[0] == this) {
            float f2 = translationX - f;
            y35 y35Var = eraVar.m2;
            if (y35Var != null) {
                float f3 = eraVar.n2 + f2;
                eraVar.n2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    eraVar.n2 = f3 - i2;
                    y35Var.h(i2, 0);
                }
            }
        }
        if (eraVar.j1 && (ypaVar = ypaVarArr[0]) == this) {
            float abs = Math.abs(ypaVar.getTranslationX()) / ypaVarArr[0].getMeasuredWidth();
            eraVar.k1(abs, ypaVarArr[1].F);
            if (eraVar.r()) {
                byte b = eraVar.A0;
                if (b == 2) {
                    eraVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    eraVar.r0 = abs;
                }
                eraVar.P1(abs);
                float W = eraVar.W(abs);
                eraVar.s0 = W;
                ImageView imageView = eraVar.u0;
                if (W != 0.0f && eraVar.r() && !eraVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                eraVar.r0 = 0.0f;
            }
            eraVar.L1(false);
        }
        eraVar.D();
        dm3 dm3Var = eraVar.S0;
        if (dm3Var != null) {
            dm3Var.setTranslationY(eraVar.Q1);
        }
    }
}
