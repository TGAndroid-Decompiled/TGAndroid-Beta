package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class loa extends eqa {
    public final kra Q;

    public loa(kra kraVar, Context context) {
        super(context);
        this.Q = kraVar;
    }

    @Override
    public final void setTranslationX(float f) {
        eqa eqaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        kra kraVar = this.Q;
        eqa[] eqaVarArr = kraVar.n0;
        if (eqaVarArr[0] == this) {
            float f2 = translationX - f;
            y35 y35Var = kraVar.m2;
            if (y35Var != null) {
                float f3 = kraVar.n2 + f2;
                kraVar.n2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    kraVar.n2 = f3 - i2;
                    y35Var.h(i2, 0);
                }
            }
        }
        if (kraVar.j1 && (eqaVar = eqaVarArr[0]) == this) {
            float abs = Math.abs(eqaVar.getTranslationX()) / eqaVarArr[0].getMeasuredWidth();
            kraVar.k1(abs, eqaVarArr[1].F);
            if (kraVar.s()) {
                byte b = kraVar.A0;
                if (b == 2) {
                    kraVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    kraVar.r0 = abs;
                }
                kraVar.P1(abs);
                float W = kraVar.W(abs);
                kraVar.s0 = W;
                ImageView imageView = kraVar.u0;
                if (W != 0.0f && kraVar.s() && !kraVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                kraVar.r0 = 0.0f;
            }
            kraVar.L1(false);
        }
        kraVar.D();
        em3 em3Var = kraVar.S0;
        if (em3Var != null) {
            em3Var.setTranslationY(kraVar.Q1);
        }
    }
}
