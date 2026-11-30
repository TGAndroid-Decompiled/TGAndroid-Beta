package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class uia extends nka {
    public final sla Q;

    public uia(sla slaVar, Context context) {
        super(context);
        this.Q = slaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        nka nkaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        sla slaVar = this.Q;
        nka[] nkaVarArr = slaVar.n0;
        if (nkaVarArr[0] == this) {
            float f2 = translationX - f;
            sz4 sz4Var = slaVar.h2;
            if (sz4Var != null) {
                float f3 = slaVar.i2 + f2;
                slaVar.i2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    slaVar.i2 = f3 - i2;
                    sz4Var.h(i2, 0);
                }
            }
        }
        if (slaVar.j1 && (nkaVar = nkaVarArr[0]) == this) {
            float abs = Math.abs(nkaVar.getTranslationX()) / nkaVarArr[0].getMeasuredWidth();
            slaVar.g1(abs, nkaVarArr[1].F);
            if (slaVar.q()) {
                byte b = slaVar.A0;
                if (b == 2) {
                    slaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    slaVar.r0 = abs;
                }
                slaVar.K1(abs);
                float U = slaVar.U(abs);
                slaVar.s0 = U;
                ImageView imageView = slaVar.u0;
                if (U != 0.0f && slaVar.q() && !slaVar.k0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                slaVar.r0 = 0.0f;
            }
            slaVar.G1(false);
        }
        slaVar.C();
        gk3 gk3Var = slaVar.S0;
        if (gk3Var != null) {
            gk3Var.setTranslationY(slaVar.O1);
        }
    }
}
