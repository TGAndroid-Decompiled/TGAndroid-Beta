package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class ooa extends spa {
    public final uqa U;

    public ooa(uqa uqaVar, Context context) {
        super(context);
        this.U = uqaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        spa spaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        uqa uqaVar = this.U;
        spa[] spaVarArr = uqaVar.b0;
        if (spaVarArr[0] == this) {
            float f2 = translationX - f;
            c65 c65Var = uqaVar.W1;
            if (c65Var != null) {
                float f3 = uqaVar.X1 + f2;
                uqaVar.X1 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    uqaVar.X1 = f3 - i2;
                    c65Var.h(i2, 0);
                }
            }
        }
        if (uqaVar.Z0 && (spaVar = spaVarArr[0]) == this) {
            float abs = Math.abs(spaVar.getTranslationX()) / spaVarArr[0].getMeasuredWidth();
            uqaVar.n1(abs, spaVarArr[1].y);
            if (uqaVar.q()) {
                byte b = uqaVar.o0;
                if (b == 2) {
                    uqaVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    uqaVar.f0 = abs;
                }
                uqaVar.Q1(abs);
                float W = uqaVar.W(abs);
                uqaVar.g0 = W;
                ImageView imageView = uqaVar.i0;
                if (W != 0.0f && uqaVar.q() && !uqaVar.o0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                uqaVar.f0 = 0.0f;
            }
            uqaVar.M1(false);
        }
        uqaVar.C();
        cn3 cn3Var = uqaVar.G0;
        if (cn3Var != null) {
            cn3Var.setTranslationY(uqaVar.B1);
        }
    }
}
