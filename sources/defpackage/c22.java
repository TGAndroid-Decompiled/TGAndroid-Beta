package defpackage;

import android.os.SystemClock;
import android.view.Choreographer;
import j$.util.Objects;
import org.telegram.ui.Components.l;
import org.telegram.utils.twidget.z;
import org.webrtc.RenderSynchronizer;
public final class c22 implements Choreographer.FrameCallback {
    public final byte a;
    public final Object b;

    public c22(Object obj, byte b) {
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
                y12 y12Var = ((l) obj).n1.R3;
                Objects.requireNonNull(y12Var);
                cn.g3(new xq1(y12Var, (byte) 19));
                return;
            case 1:
                r05 r05Var = (r05) obj;
                if (r05Var.J.get()) {
                    long j2 = r05Var.b;
                    if (j2 == 0) {
                        r05Var.b = j;
                    } else {
                        int i = ((j - j2) > 1000000000L ? 1 : ((j - j2) == 1000000000L ? 0 : -1));
                        int i2 = r05Var.a;
                        if (i >= 0) {
                            r05Var.c = i2;
                            r05Var.f = r05Var.e.getAndSet(0);
                            r05Var.a = 0;
                            r05Var.b = j;
                        } else {
                            r05Var.a = i2 + 1;
                        }
                    }
                    Choreographer.getInstance().postFrameCallback(r05Var.d);
                    return;
                }
                return;
            case 2:
                ux6 ux6Var = (ux6) obj;
                ux6Var.j = false;
                ux6Var.e();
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
