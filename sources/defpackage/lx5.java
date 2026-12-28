package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;
public final class lx5 implements ubf {
    public final s a;

    public lx5(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        hx9 hx9Var;
        s sVar = this.a;
        if (sVar.V != null && (hx9Var = sVar.b0) != null) {
            float max = Math.max(1.01f, Math.min(10.0f, hx9Var.d));
            ValueAnimator valueAnimator = sVar.e2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            vbf vbfVar = sVar.c2;
            if (vbfVar != null && vbfVar.K && vbfVar.L) {
                float max2 = Math.max(1.0f, Math.min(max, f));
                sVar.d2 = max2;
                float f2 = (max2 - 1.0f) / (max - 1.0f);
                sVar.D0 = f2;
                sVar.V.G(f2);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.d2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
            sVar.e2 = ofFloat;
            ofFloat.addUpdateListener(new ao1(sVar, max, (byte) 6));
            sVar.e2.setDuration(260L);
            sVar.e2.addListener(new px5(sVar, (byte) 0));
            sVar.e2.setInterpolator(h63.h);
            sVar.e2.start();
        }
    }
}
