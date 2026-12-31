package defpackage;

import android.os.SystemClock;
import android.view.animation.OvershootInterpolator;
import org.telegram.ui.Components.s;
public final class bu5 implements Runnable {
    public final byte a;
    public final s b;

    public bu5(s sVar, byte b) {
        this.a = b;
        this.b = sVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s sVar = this.b;
        switch (b) {
            case 0:
                lu5 lu5Var = sVar.y;
                if (sVar.p0 && sVar.getVisibility() == 0 && !sVar.R(true)) {
                    lu5Var.setAlpha(1.0f);
                    lu5Var.setScaleX(1.0f);
                    lu5Var.setScaleY(1.0f);
                    sVar.L.setAlpha(1.0f);
                    return;
                }
                return;
            case 1:
                jt9 jt9Var = sVar.b0;
                if (jt9Var != null && jt9Var.a == 3) {
                    long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    long j = sVar.L0;
                    if (j == 0 || elapsedRealtimeNanos - j >= 70000000) {
                        sVar.d0();
                        return;
                    }
                    return;
                }
                return;
            case 2:
                OvershootInterpolator overshootInterpolator = s.T2;
                sVar.b0();
                return;
            case 3:
                OvershootInterpolator overshootInterpolator2 = s.T2;
                sVar.r();
                return;
            default:
                OvershootInterpolator overshootInterpolator3 = s.T2;
                sVar.E();
                return;
        }
    }
}
