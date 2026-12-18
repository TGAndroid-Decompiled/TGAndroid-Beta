package defpackage;

import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.s;
public final class b26 implements Runnable {
    public final byte a;
    public final s b;

    public b26(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override
    public final void run() {
        q5a q5aVar;
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                k26 k26Var = sVar.x;
                if (sVar.o0 && sVar.getVisibility() == 0 && !sVar.O(true)) {
                    k26Var.setAlpha(1.0f);
                    k26Var.setScaleX(1.0f);
                    k26Var.setScaleY(1.0f);
                    sVar.K.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                q5a q5aVar2 = sVar.a0;
                if (q5aVar2 != null && q5aVar2.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = sVar.K0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        sVar.a0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                OvershootInterpolator overshootInterpolator = s.M2;
                sVar.Y();
                return;
            case 3:
                OvershootInterpolator overshootInterpolator2 = s.M2;
                sVar.r();
                return;
            default:
                OvershootInterpolator overshootInterpolator3 = s.M2;
                r5a r5aVar = sVar.V;
                if (r5aVar != null && (q5aVar = sVar.a0) != null) {
                    if (q5aVar.a == 3) {
                        sVar.C();
                        return;
                    } else if (q5aVar.e) {
                        r5aVar.v();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
