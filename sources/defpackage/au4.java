package defpackage;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;
public final class au4 implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public au4(Object obj, byte b) {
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
                du4 du4Var = (du4) obj;
                if (du4Var.G.get()) {
                    long j2 = du4Var.b;
                    if (j2 == 0) {
                        du4Var.b = j;
                    } else {
                        int i = ((j - j2) > 1000000000L ? 1 : ((j - j2) == 1000000000L ? 0 : -1));
                        int i2 = du4Var.a;
                        if (i >= 0) {
                            du4Var.c = i2;
                            du4Var.f = du4Var.e.getAndSet(0);
                            du4Var.a = 0;
                            du4Var.b = j;
                        } else {
                            du4Var.a = i2 + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(du4Var.d);
                    return;
                }
                return;
            case 1:
                io6 io6Var = (io6) obj;
                io6Var.j = false;
                io6Var.e();
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                return;
            case 4:
                gva gvaVar = (gva) obj;
                Rect rect = gvaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - gvaVar.h > 32 && !gvaVar.j && !rect.isEmpty()) {
                    gvaVar.h = currentTimeMillis;
                    gvaVar.j = true;
                    gvaVar.o.set(rect);
                    gvaVar.a.postRunnable(new fva(gvaVar, (gvaVar.d + 1) % 2, (byte) 0));
                }
                rect.set(0, 0, 0, 0);
                gvaVar.l = false;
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
