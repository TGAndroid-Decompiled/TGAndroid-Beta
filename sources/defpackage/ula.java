package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class ula extends nna {
    public final toa Q;

    public ula(toa toaVar, Context context) {
        super(context);
        this.Q = toaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        nna nnaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        toa toaVar = this.Q;
        nna[] nnaVarArr = toaVar.n0;
        if (nnaVarArr[0] == this) {
            float f2 = translationX - f;
            d25 d25Var = toaVar.h2;
            if (d25Var != null) {
                float f3 = toaVar.i2 + f2;
                toaVar.i2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    toaVar.i2 = f3 - i2;
                    d25Var.h(i2, 0);
                }
            }
        }
        if (toaVar.j1 && (nnaVar = nnaVarArr[0]) == this) {
            float abs = Math.abs(nnaVar.getTranslationX()) / nnaVarArr[0].getMeasuredWidth();
            toaVar.g1(abs, nnaVarArr[1].F);
            if (toaVar.q()) {
                byte b = toaVar.A0;
                if (b == 2) {
                    toaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    toaVar.r0 = abs;
                }
                toaVar.K1(abs);
                float U = toaVar.U(abs);
                toaVar.s0 = U;
                ImageView imageView = toaVar.u0;
                if (U != 0.0f && toaVar.q() && !toaVar.k0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                toaVar.r0 = 0.0f;
            }
            toaVar.G1(false);
        }
        toaVar.C();
        ul3 ul3Var = toaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(toaVar.O1);
        }
    }
}
