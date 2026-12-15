package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class rpa extends lra {
    public final rsa Q;

    public rpa(rsa rsaVar, Context context) {
        super(context);
        this.Q = rsaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        lra lraVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        rsa rsaVar = this.Q;
        lra[] lraVarArr = rsaVar.n0;
        if (lraVarArr[0] == this) {
            float f2 = translationX - f;
            m45 m45Var = rsaVar.m2;
            if (m45Var != null) {
                float f3 = rsaVar.n2 + f2;
                rsaVar.n2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    rsaVar.n2 = f3 - i2;
                    m45Var.h(i2, 0);
                }
            }
        }
        if (rsaVar.j1 && (lraVar = lraVarArr[0]) == this) {
            float abs = Math.abs(lraVar.getTranslationX()) / lraVarArr[0].getMeasuredWidth();
            rsaVar.k1(abs, lraVarArr[1].F);
            if (rsaVar.s()) {
                byte b = rsaVar.A0;
                if (b == 2) {
                    rsaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    rsaVar.r0 = abs;
                }
                rsaVar.P1(abs);
                float W = rsaVar.W(abs);
                rsaVar.s0 = W;
                ImageView imageView = rsaVar.u0;
                if (W != 0.0f && rsaVar.s() && !rsaVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                rsaVar.r0 = 0.0f;
            }
            rsaVar.L1(false);
        }
        rsaVar.D();
        rm3 rm3Var = rsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(rsaVar.Q1);
        }
    }
}
