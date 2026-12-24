package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class hza extends w0b {
    public final a2b U;

    public hza(a2b a2bVar, Context context) {
        super(context);
        this.U = a2bVar;
    }

    @Override
    public final void setTranslationX(float f) {
        w0b w0bVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        a2b a2bVar = this.U;
        w0b[] w0bVarArr = a2bVar.b0;
        if (w0bVarArr[0] == this) {
            float f2 = translationX - f;
            ka5 ka5Var = a2bVar.W1;
            if (ka5Var != null) {
                float f3 = a2bVar.X1 + f2;
                a2bVar.X1 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    a2bVar.X1 = f3 - i2;
                    ka5Var.h(i2, 0);
                }
            }
        }
        if (a2bVar.Z0 && (w0bVar = w0bVarArr[0]) == this) {
            float abs = Math.abs(w0bVar.getTranslationX()) / w0bVarArr[0].getMeasuredWidth();
            a2bVar.m1(abs, w0bVarArr[1].y);
            if (a2bVar.q()) {
                byte b = a2bVar.o0;
                if (b == 2) {
                    a2bVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    a2bVar.f0 = abs;
                }
                a2bVar.P1(abs);
                float V = a2bVar.V(abs);
                a2bVar.g0 = V;
                ImageView imageView = a2bVar.i0;
                if (V != 0.0f && a2bVar.q() && !a2bVar.n0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                a2bVar.f0 = 0.0f;
            }
            a2bVar.L1(false);
        }
        a2bVar.C();
        jq3 jq3Var = a2bVar.G0;
        if (jq3Var != null) {
            jq3Var.setTranslationY(a2bVar.B1);
        }
    }
}
