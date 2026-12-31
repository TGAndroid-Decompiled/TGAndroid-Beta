package defpackage;

import android.animation.ValueAnimator;
import org.telegram.ui.Components.s;
public final class cu5 implements tnf {
    public final s a;

    public cu5(s sVar) {
        this.a = sVar;
    }

    public final void a(float f) {
        dt9 dt9Var;
        s sVar = this.a;
        if (sVar.W != null && (dt9Var = sVar.c0) != null) {
            float max = Math.max(1.01f, Math.min(10.0f, dt9Var.d));
            ValueAnimator valueAnimator = sVar.f2;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            unf unfVar = sVar.d2;
            if (unfVar != null && unfVar.K && unfVar.L) {
                float max2 = Math.max(1.0f, Math.min(max, f));
                sVar.e2 = max2;
                float f2 = (max2 - 1.0f) / (max - 1.0f);
                sVar.E0 = f2;
                sVar.W.G(f2);
                return;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat((float) Math.log(sVar.e2), (float) Math.log(Math.max(1.0f, Math.min(max, f))));
            sVar.f2 = ofFloat;
            ofFloat.addUpdateListener(new gn1(sVar, max, (byte) 6));
            sVar.f2.setDuration(260L);
            sVar.f2.addListener(new gu5(sVar, (byte) 0));
            sVar.f2.setInterpolator(t43.h);
            sVar.f2.start();
        }
    }
}
