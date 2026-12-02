package defpackage;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;
public final class bu4 implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public bu4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void doFrame(long j) {
        boolean z;
        boolean z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eu4 eu4Var = (eu4) obj;
                if (eu4Var.G.get()) {
                    long j2 = eu4Var.b;
                    if (j2 == 0) {
                        eu4Var.b = j;
                    } else {
                        int i = ((j - j2) > 1000000000L ? 1 : ((j - j2) == 1000000000L ? 0 : -1));
                        int i2 = eu4Var.a;
                        if (i >= 0) {
                            eu4Var.c = i2;
                            eu4Var.f = eu4Var.e.getAndSet(0);
                            eu4Var.a = 0;
                            eu4Var.b = j;
                        } else {
                            eu4Var.a = i2 + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(eu4Var.d);
                    return;
                }
                return;
            case 1:
                jo6 jo6Var = (jo6) obj;
                jo6Var.j = false;
                jo6Var.e();
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                return;
            case 4:
                hva hvaVar = (hva) obj;
                Rect rect = hvaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - hvaVar.h > 32 && !hvaVar.j && !rect.isEmpty()) {
                    hvaVar.h = currentTimeMillis;
                    hvaVar.j = true;
                    hvaVar.o.set(rect);
                    hvaVar.a.postRunnable(new gva(hvaVar, (hvaVar.d + 1) % 2, (byte) 0));
                }
                rect.set(0, 0, 0, 0);
                hvaVar.l = false;
                return;
            default:
                z zVar = (z) obj;
                zVar.J = false;
                long j3 = zVar.v;
                if (!zVar.A && j3 != 0 && zVar.o.compareAndSet(false, true)) {
                    if (zVar.L && (zVar.r.getAndSet(false) | zVar.q.get())) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zVar.L && zVar.p.getAndSet(false)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        zVar.c0 = j;
                    }
                    zVar.Z = SystemClock.uptimeMillis();
                    if (!zVar.a0) {
                        zVar.a0 = true;
                        zVar.a.postDelayed(zVar.b0, 5000L);
                    }
                    zVar.c.j(j3, ((float) (j - zVar.m)) / 1000000.0f, z2, z, zVar.n.getAndSet(false));
                    return;
                }
                return;
        }
    }
}
