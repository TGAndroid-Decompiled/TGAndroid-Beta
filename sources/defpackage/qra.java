package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class qra extends gta {
    public final kua R;

    public qra(kua kuaVar, Context context) {
        super(context);
        this.R = kuaVar;
    }

    @Override
    public final void setTranslationX(float f) {
        gta gtaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        kua kuaVar = this.R;
        gta[] gtaVarArr = kuaVar.V;
        if (gtaVarArr[0] == this) {
            float f2 = translationX - f;
            x45 x45Var = kuaVar.T1;
            if (x45Var != null) {
                float f3 = kuaVar.U1 + f2;
                kuaVar.U1 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    kuaVar.U1 = f3 - i2;
                    x45Var.h(i2, 0);
                }
            }
        }
        if (kuaVar.W0 && (gtaVar = gtaVarArr[0]) == this) {
            float abs = Math.abs(gtaVar.getTranslationX()) / gtaVarArr[0].getMeasuredWidth();
            kuaVar.m1(abs, gtaVarArr[1].y);
            if (kuaVar.q()) {
                byte b = kuaVar.l0;
                if (b == 2) {
                    kuaVar.c0 = 1.0f - abs;
                } else if (b == 1) {
                    kuaVar.c0 = abs;
                }
                kuaVar.P1(abs);
                float V = kuaVar.V(abs);
                kuaVar.d0 = V;
                ImageView imageView = kuaVar.f0;
                if (V != 0.0f && kuaVar.q() && !kuaVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                kuaVar.c0 = 0.0f;
            }
            kuaVar.L1(false);
        }
        kuaVar.C();
        rm3 rm3Var = kuaVar.D0;
        if (rm3Var != null) {
            rm3Var.setTranslationY(kuaVar.y1);
        }
    }
}
