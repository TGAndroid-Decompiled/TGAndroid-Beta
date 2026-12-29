package defpackage;

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;
public final class d02 implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public d02(Object obj, byte b) {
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
                zz1 zz1Var = ((l) obj).n1.R3;
                Objects.requireNonNull(zz1Var);
                nm.h3(new jp1(zz1Var, (byte) 19));
                return;
            case 1:
                ow4 ow4Var = (ow4) obj;
                if (ow4Var.J.get()) {
                    long j2 = ow4Var.b;
                    if (j2 == 0) {
                        ow4Var.b = j;
                    } else {
                        int i = ((j - j2) > 1000000000L ? 1 : ((j - j2) == 1000000000L ? 0 : -1));
                        int i2 = ow4Var.a;
                        if (i >= 0) {
                            ow4Var.c = i2;
                            ow4Var.f = ow4Var.e.getAndSet(0);
                            ow4Var.a = 0;
                            ow4Var.b = j;
                        } else {
                            ow4Var.a = i2 + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(ow4Var.d);
                    return;
                }
                return;
            case 2:
                es6 es6Var = (es6) obj;
                es6Var.j = false;
                es6Var.e();
                return;
            case 3:
                ((Runnable) obj).run();
                return;
            case 4:
                ((RenderSynchronizer) obj).onDisplayRefreshCycleBegin(j);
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
