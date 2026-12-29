package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;
public final class mx5 implements qff {
    public final s a;

    public mx5(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        bz9 bz9Var;
        s sVar = this.a;
        if (sVar.W != null && (bz9Var = sVar.c0) != null) {
            float max = Math.max(1.01f, Math.min(10.0f, bz9Var.d));
            ValueAnimator valueAnimator = sVar.f2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            rff rffVar = sVar.d2;
            if (rffVar != null && rffVar.K && rffVar.L) {
                float max2 = Math.max(1.0f, Math.min(max, f));
                sVar.e2 = max2;
                float f2 = (max2 - 1.0f) / (max - 1.0f);
                sVar.E0 = f2;
                sVar.W.G(f2);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.e2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
            sVar.f2 = ofFloat;
            ofFloat.addUpdateListener(new bo1(sVar, max, (byte) 6));
            sVar.f2.setDuration(260L);
            sVar.f2.addListener(new qx5(sVar, (byte) 0));
            sVar.f2.setInterpolator(i63.h);
            sVar.f2.start();
        }
    }
}
