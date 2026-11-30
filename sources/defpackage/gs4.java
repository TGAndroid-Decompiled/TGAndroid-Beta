package defpackage;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.Choreographer;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;
public final class gs4 implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public gs4(Object obj, byte b) {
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
                js4 js4Var = (js4) obj;
                if (js4Var.G.get()) {
                    long j2 = js4Var.b;
                    if (j2 == 0) {
                        js4Var.b = j;
                    } else {
                        int i = ((j - j2) > 1000000000L ? 1 : ((j - j2) == 1000000000L ? 0 : -1));
                        int i2 = js4Var.a;
                        if (i >= 0) {
                            js4Var.c = i2;
                            js4Var.f = js4Var.e.getAndSet(0);
                            js4Var.a = 0;
                            js4Var.b = j;
                        } else {
                            js4Var.a = i2 + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(js4Var.d);
                    return;
                }
                return;
            case 1:
                ol6 ol6Var = (ol6) obj;
                ol6Var.j = false;
                ol6Var.c();
                return;
            case 2:
                ((Runnable) obj).run();
                return;
            case 3:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
                return;
            case 4:
                bsa bsaVar = (bsa) obj;
                Rect rect = bsaVar.m;
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - bsaVar.h > 32 && !bsaVar.j && !rect.isEmpty()) {
                    bsaVar.h = currentTimeMillis;
                    bsaVar.j = true;
                    bsaVar.o.set(rect);
                    bsaVar.a.postRunnable(new asa(bsaVar, (bsaVar.d + 1) % 2, (byte) 0));
                }
                rect.set(0, 0, 0, 0);
                bsaVar.l = false;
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
