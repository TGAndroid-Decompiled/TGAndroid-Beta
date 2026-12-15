package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class npa extends gra {
    public final nsa Q;

    public npa(nsa nsaVar, Context context) {
        super(context);
        this.Q = nsaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        gra graVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        nsa nsaVar = this.Q;
        gra[] graVarArr = nsaVar.n0;
        if (graVarArr[0] == this) {
            float f2 = translationX - f;
            j45 j45Var = nsaVar.m2;
            if (j45Var != null) {
                float f3 = nsaVar.n2 + f2;
                nsaVar.n2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    nsaVar.n2 = f3 - i2;
                    j45Var.h(i2, 0);
                }
            }
        }
        if (nsaVar.j1 && (graVar = graVarArr[0]) == this) {
            float abs = Math.abs(graVar.getTranslationX()) / graVarArr[0].getMeasuredWidth();
            nsaVar.k1(abs, graVarArr[1].F);
            if (nsaVar.s()) {
                byte b = nsaVar.A0;
                if (b == 2) {
                    nsaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    nsaVar.r0 = abs;
                }
                nsaVar.P1(abs);
                float W = nsaVar.W(abs);
                nsaVar.s0 = W;
                ImageView imageView = nsaVar.u0;
                if (W != 0.0f && nsaVar.s() && !nsaVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                nsaVar.r0 = 0.0f;
            }
            nsaVar.L1(false);
        }
        nsaVar.D();
        qm3 qm3Var = nsaVar.S0;
        if (qm3Var != null) {
            qm3Var.setTranslationY(nsaVar.Q1);
        }
    }
}
