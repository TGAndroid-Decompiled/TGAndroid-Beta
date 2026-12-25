package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;
public final class f36 implements s0d {
    public final s a;

    public f36(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        x5a x5aVar;
        s sVar = this.a;
        if (sVar.V != null && (x5aVar = sVar.b0) != null) {
            float max = Math.max(1.01f, Math.min(10.0f, x5aVar.d));
            ValueAnimator valueAnimator = sVar.e2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            t0d t0dVar = sVar.c2;
            if (t0dVar != null && t0dVar.K && t0dVar.L) {
                float max2 = Math.max(1.0f, Math.min(max, f));
                sVar.d2 = max2;
                float f2 = (max2 - 1.0f) / (max - 1.0f);
                sVar.D0 = f2;
                sVar.V.G(f2);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.d2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
            sVar.e2 = ofFloat;
            ofFloat.addUpdateListener(new pp1(sVar, max, (byte) 6));
            sVar.e2.setDuration(260L);
            sVar.e2.addListener(new j36(sVar, (byte) 0));
            sVar.e2.setInterpolator(k93.h);
            sVar.e2.start();
        }
    }
}
