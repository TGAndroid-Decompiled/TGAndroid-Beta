package defpackage;

import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.s;
public final class i36 implements Runnable {
    public final byte a;
    public final s b;

    public i36(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override
    public final void run() {
        e7a e7aVar;
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                r36 r36Var = sVar.x;
                if (sVar.o0 && sVar.getVisibility() == 0 && !sVar.O(true)) {
                    r36Var.setAlpha(1.0f);
                    r36Var.setScaleX(1.0f);
                    r36Var.setScaleY(1.0f);
                    sVar.K.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                e7a e7aVar2 = sVar.a0;
                if (e7aVar2 != null && e7aVar2.a == 3) {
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
                f7a f7aVar = sVar.V;
                if (f7aVar != null && (e7aVar = sVar.a0) != null) {
                    if (e7aVar.a == 3) {
                        sVar.C();
                        return;
                    } else if (e7aVar.e) {
                        f7aVar.v();
                        return;
                    } else {
                        return;
                    }
                }
                return;
        }
    }
}
