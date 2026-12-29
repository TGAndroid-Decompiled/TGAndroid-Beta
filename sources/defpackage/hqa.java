package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class hqa extends lra {
    public final nsa U;

    public hqa(nsa nsaVar, Context context) {
        super(context);
        this.U = nsaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        lra lraVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        nsa nsaVar = this.U;
        lra[] lraVarArr = nsaVar.b0;
        if (lraVarArr[0] == this) {
            float f2 = translationX - f;
            d65 d65Var = nsaVar.W1;
            if (d65Var != null) {
                float f3 = nsaVar.X1 + f2;
                nsaVar.X1 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    nsaVar.X1 = f3 - i2;
                    d65Var.h(i2, 0);
                }
            }
        }
        if (nsaVar.Z0 && (lraVar = lraVarArr[0]) == this) {
            float abs = Math.abs(lraVar.getTranslationX()) / lraVarArr[0].getMeasuredWidth();
            nsaVar.n1(abs, lraVarArr[1].y);
            if (nsaVar.q()) {
                byte b = nsaVar.o0;
                if (b == 2) {
                    nsaVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    nsaVar.f0 = abs;
                }
                nsaVar.Q1(abs);
                float W = nsaVar.W(abs);
                nsaVar.g0 = W;
                ImageView imageView = nsaVar.i0;
                if (W != 0.0f && nsaVar.q() && !nsaVar.o0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                nsaVar.f0 = 0.0f;
            }
            nsaVar.M1(false);
        }
        nsaVar.C();
        dn3 dn3Var = nsaVar.G0;
        if (dn3Var != null) {
            dn3Var.setTranslationY(nsaVar.B1);
        }
    }
}
