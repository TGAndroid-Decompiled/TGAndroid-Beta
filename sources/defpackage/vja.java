package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class vja extends wka {
    public final tla U;

    public vja(tla tlaVar, Context context) {
        super(context);
        this.U = tlaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        wka wkaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        tla tlaVar = this.U;
        wka[] wkaVarArr = tlaVar.b0;
        if (wkaVarArr[0] == this) {
            float f2 = translationX - f;
            j35 j35Var = tlaVar.W1;
            if (j35Var != null) {
                float f3 = tlaVar.X1 + f2;
                tlaVar.X1 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    tlaVar.X1 = f3 - i2;
                    j35Var.h(i2, 0);
                }
            }
        }
        if (tlaVar.Z0 && (wkaVar = wkaVarArr[0]) == this) {
            float abs = Math.abs(wkaVar.getTranslationX()) / wkaVarArr[0].getMeasuredWidth();
            tlaVar.n1(abs, wkaVarArr[1].y);
            if (tlaVar.q()) {
                byte b = tlaVar.o0;
                if (b == 2) {
                    tlaVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    tlaVar.f0 = abs;
                }
                tlaVar.Q1(abs);
                float W = tlaVar.W(abs);
                tlaVar.g0 = W;
                ImageView imageView = tlaVar.i0;
                if (W != 0.0f && tlaVar.q() && !tlaVar.o0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                tlaVar.f0 = 0.0f;
            }
            tlaVar.M1(false);
        }
        tlaVar.C();
        ml3 ml3Var = tlaVar.G0;
        if (ml3Var != null) {
            ml3Var.setTranslationY(tlaVar.B1);
        }
    }
}
