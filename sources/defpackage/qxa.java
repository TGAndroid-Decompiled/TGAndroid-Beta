package defpackage;

import android.content.Context;
import android.widget.ImageView;
public final class qxa extends hza {
    public final m0b U;

    public qxa(m0b m0bVar, Context context) {
        super(context);
        this.U = m0bVar;
    }

    @Override
    public final void setTranslationX(float f) {
        hza hzaVar;
        int i;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        m0b m0bVar = this.U;
        hza[] hzaVarArr = m0bVar.b0;
        if (hzaVarArr[0] == this) {
            float f2 = translationX - f;
            b95 b95Var = m0bVar.V1;
            if (b95Var != null) {
                float f3 = m0bVar.W1 + f2;
                m0bVar.W1 = f3;
                int i2 = (int) f3;
                if (i2 != 0) {
                    m0bVar.W1 = f3 - i2;
                    b95Var.h(i2, 0);
                }
            }
        }
        if (m0bVar.X0 && (hzaVar = hzaVarArr[0]) == this) {
            float abs = Math.abs(hzaVar.getTranslationX()) / hzaVarArr[0].getMeasuredWidth();
            m0bVar.l1(abs, hzaVarArr[1].y);
            if (m0bVar.q()) {
                byte b = m0bVar.o0;
                if (b == 2) {
                    m0bVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    m0bVar.f0 = abs;
                }
                m0bVar.O1(abs);
                float U = m0bVar.U(abs);
                m0bVar.g0 = U;
                ImageView imageView = m0bVar.i0;
                if (U != 0.0f && m0bVar.q() && !m0bVar.m0()) {
                    i = 0;
                } else {
                    i = 4;
                }
                imageView.setVisibility(i);
            } else {
                m0bVar.f0 = 0.0f;
            }
            m0bVar.K1(false);
        }
        m0bVar.C();
        ep3 ep3Var = m0bVar.G0;
        if (ep3Var != null) {
            ep3Var.setTranslationY(m0bVar.z1);
        }
    }
}
