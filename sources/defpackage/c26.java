package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;
public final class c26 implements tzc {
    public final s a;

    public c26(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        j5a j5aVar;
        s sVar = this.a;
        if (sVar.V != null && (j5aVar = sVar.b0) != null) {
            float max = Math.max(1.01f, Math.min(10.0f, j5aVar.d));
            ValueAnimator valueAnimator = sVar.b2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            uzc uzcVar = sVar.Z1;
            if (uzcVar != null && uzcVar.K && uzcVar.L) {
                float max2 = Math.max(1.0f, Math.min(max, f));
                sVar.a2 = max2;
                float f2 = (max2 - 1.0f) / (max - 1.0f);
                sVar.D0 = f2;
                sVar.V.E(f2);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.a2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
            sVar.b2 = ofFloat;
            ofFloat.addUpdateListener(new to1(sVar, max, (byte) 6));
            sVar.b2.setDuration(260L);
            sVar.b2.addListener(new g26(sVar, (byte) 0));
            sVar.b2.setInterpolator(i83.h);
            sVar.b2.start();
        }
    }
}
