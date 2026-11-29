package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class bja extends uka {
    public final zla Q;

    public bja(zla zlaVar, Context context) {
        super(context);
        this.Q = zlaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        uka ukaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        zla zlaVar = this.Q;
        uka[] ukaVarArr = zlaVar.n0;
        if (ukaVarArr[0] == this) {
            float f2 = translationX - f;
            o05 o05Var = zlaVar.h2;
            if (o05Var != null) {
                float f3 = zlaVar.i2 + f2;
                zlaVar.i2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    zlaVar.i2 = f3 - i2;
                    o05Var.h(i2, 0);
                }
            }
        }
        if (zlaVar.j1 && (ukaVar = ukaVarArr[0]) == this) {
            float abs = Math.abs(ukaVar.getTranslationX()) / ukaVarArr[0].getMeasuredWidth();
            zlaVar.g1(abs, ukaVarArr[1].F);
            if (zlaVar.q()) {
                byte b = zlaVar.A0;
                if (b == 2) {
                    zlaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    zlaVar.r0 = abs;
                }
                zlaVar.K1(abs);
                float U = zlaVar.U(abs);
                zlaVar.s0 = U;
                ImageView imageView = zlaVar.u0;
                if (U != 0.0f && zlaVar.q() && !zlaVar.k0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                zlaVar.r0 = 0.0f;
            }
            zlaVar.G1(false);
        }
        zlaVar.C();
        el3 el3Var = zlaVar.S0;
        if (el3Var != null) {
            el3Var.setTranslationY(zlaVar.O1);
        }
    }
}
