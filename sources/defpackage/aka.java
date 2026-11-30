package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class aka extends tla {
    public final yma Q;

    public aka(yma ymaVar, Context context) {
        super(context);
        this.Q = ymaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        tla tlaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        yma ymaVar = this.Q;
        tla[] tlaVarArr = ymaVar.n0;
        if (tlaVarArr[0] == this) {
            float f2 = translationX - f;
            n05 n05Var = ymaVar.h2;
            if (n05Var != null) {
                float f3 = ymaVar.i2 + f2;
                ymaVar.i2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    ymaVar.i2 = f3 - i2;
                    n05Var.h(i2, 0);
                }
            }
        }
        if (ymaVar.j1 && (tlaVar = tlaVarArr[0]) == this) {
            float abs = Math.abs(tlaVar.getTranslationX()) / tlaVarArr[0].getMeasuredWidth();
            ymaVar.g1(abs, tlaVarArr[1].F);
            if (ymaVar.q()) {
                byte b = ymaVar.A0;
                if (b == 2) {
                    ymaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    ymaVar.r0 = abs;
                }
                ymaVar.K1(abs);
                float U = ymaVar.U(abs);
                ymaVar.s0 = U;
                ImageView imageView = ymaVar.u0;
                if (U != 0.0f && ymaVar.q() && !ymaVar.k0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                ymaVar.r0 = 0.0f;
            }
            ymaVar.G1(false);
        }
        ymaVar.C();
        jk3 jk3Var = ymaVar.S0;
        if (jk3Var != null) {
            jk3Var.setTranslationY(ymaVar.O1);
        }
    }
}
