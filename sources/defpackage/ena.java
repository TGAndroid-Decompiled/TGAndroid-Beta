package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class ena extends xoa {
    public final bqa Q;

    public ena(bqa bqaVar, Context context) {
        super(context);
        this.Q = bqaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        xoa xoaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        bqa bqaVar = this.Q;
        xoa[] xoaVarArr = bqaVar.n0;
        if (xoaVarArr[0] == this) {
            float f2 = translationX - f;
            n25 n25Var = bqaVar.j2;
            if (n25Var != null) {
                float f3 = bqaVar.k2 + f2;
                bqaVar.k2 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    bqaVar.k2 = f3 - i2;
                    n25Var.h(i2, 0);
                }
            }
        }
        if (bqaVar.j1 && (xoaVar = xoaVarArr[0]) == this) {
            float abs = Math.abs(xoaVar.getTranslationX()) / xoaVarArr[0].getMeasuredWidth();
            bqaVar.k1(abs, xoaVarArr[1].F);
            if (bqaVar.s()) {
                byte b = bqaVar.A0;
                if (b == 2) {
                    bqaVar.r0 = 1.0f - abs;
                } else if (b == 1) {
                    bqaVar.r0 = abs;
                }
                bqaVar.P1(abs);
                float W = bqaVar.W(abs);
                bqaVar.s0 = W;
                ImageView imageView = bqaVar.u0;
                if (W != 0.0f && bqaVar.s() && !bqaVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                bqaVar.r0 = 0.0f;
            }
            bqaVar.L1(false);
        }
        bqaVar.D();
        ul3 ul3Var = bqaVar.S0;
        if (ul3Var != null) {
            ul3Var.setTranslationY(bqaVar.Q1);
        }
    }
}
