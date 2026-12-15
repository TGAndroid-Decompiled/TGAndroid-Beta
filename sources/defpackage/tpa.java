package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class tpa extends nra {
    public final tsa Q;

    public tpa(tsa tsaVar, Context context) {
        super(context);
        this.Q = tsaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        nra nraVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        tsa tsaVar = this.Q;
        nra[] nraVarArr = tsaVar.n0;
        if (nraVarArr[0] == this) {
            float f2 = translationX - f;
            o45 o45Var = tsaVar.m2;
            if (o45Var != null) {
                float f3 = tsaVar.n2 + f2;
                tsaVar.n2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    tsaVar.n2 = f3 - i2;
                    o45Var.h(i2, 0);
                }
            }
        }
        if (tsaVar.j1 && (nraVar = nraVarArr[0]) == this) {
            float abs = Math.abs(nraVar.getTranslationX()) / nraVarArr[0].getMeasuredWidth();
            tsaVar.k1(abs, nraVarArr[1].F);
            if (tsaVar.s()) {
                byte b = tsaVar.A0;
                if (b == 2) {
                    tsaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    tsaVar.r0 = abs;
                }
                tsaVar.P1(abs);
                float W = tsaVar.W(abs);
                tsaVar.s0 = W;
                ImageView imageView = tsaVar.u0;
                if (W != 0.0f && tsaVar.s() && !tsaVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                tsaVar.r0 = 0.0f;
            }
            tsaVar.L1(false);
        }
        tsaVar.D();
        rm3 rm3Var = tsaVar.S0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(tsaVar.Q1);
        }
    }
}
