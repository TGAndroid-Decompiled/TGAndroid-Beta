package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class k4a implements Runnable {
    public final byte a;
    public final w4a b;

    public k4a(w4a w4aVar, byte b) {
        this.a = b;
        this.b = w4aVar;
    }

    @Override
    public final void run() {
        m5a m5aVar;
        byte b = this.a;
        w4a w4aVar = this.b;
        switch (b) {
            case 0:
                w4aVar.V = false;
                w4aVar.f();
                y4a y4aVar = w4aVar.w;
                if (y4aVar != null) {
                    long r = y4aVar.r();
                    m5a m5aVar2 = w4aVar.v;
                    if (m5aVar2 != null && r != Long.MAX_VALUE) {
                        m5aVar2.A = Math.max(0L, r) * 1000;
                        Handler handler = m5aVar2.E;
                        if (handler != null) {
                            handler.removeCallbacks(m5aVar2.d1);
                        }
                    }
                }
                ArrayList P = w4aVar.P();
                y4a y4aVar2 = w4aVar.w;
                if (y4aVar2 != null) {
                    y4aVar2.w();
                    w4aVar.w = null;
                }
                w4aVar.Z = false;
                y6a y6aVar = (y6a) w4aVar.k.b;
                y6aVar.i.post(new i6a(y6aVar, (byte) 3));
                w4aVar.m(P);
                return;
            case 1:
                w4aVar.K();
                return;
            case 2:
                w4aVar.r();
                return;
            case 3:
                int x = w4aVar.x();
                if (x != w4aVar.F0 && (m5aVar = w4aVar.v) != null) {
                    w4aVar.F0 = x;
                    m5aVar.X0 = x;
                    Handler handler2 = m5aVar.E;
                    if (m5aVar.W0 && handler2 != null) {
                        handler2.post(new xr7(m5aVar, x, (byte) 19));
                    }
                    z4a z4aVar = w4aVar.j;
                    z4aVar.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                w4aVar.f0();
                return;
            case 5:
                w4aVar.e0 = true;
                Handler handler3 = w4aVar.n;
                if (handler3 != null) {
                    handler3.post(new k4a(w4aVar, (byte) 6));
                    return;
                }
                return;
            case 6:
                w4aVar.Z();
                return;
            case 7:
                y4a y4aVar3 = w4aVar.x;
                if (w4aVar.V && !w4aVar.Z && y4aVar3 != null && w4aVar.w == y4aVar3) {
                    w4aVar.x = null;
                    w4aVar.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (w4aVar.V && !w4aVar.Z && !w4aVar.e0 && w4aVar.z != null) {
                    z4a z4aVar2 = w4aVar.j;
                    z4aVar2.b("active camera first frame timeout: dualActive=" + w4aVar.n0 + ", captureFrames=" + w4aVar.b1 + ", retried=" + w4aVar.f0 + ", segmentElapsedMs=" + w4a.y(w4aVar.G0));
                    if (w4aVar.f0) {
                        w4aVar.R(new IllegalStateException("The camera delivered no frames"));
                        return;
                    }
                    w4aVar.f0 = true;
                    if (w4aVar.n0) {
                        w4aVar.z("active camera delivered no frames", null, false);
                        return;
                    } else {
                        w4aVar.j("active camera delivered no frames", null);
                        return;
                    }
                }
                return;
            default:
                if (w4aVar.n0 && w4aVar.M > 0.0f) {
                    if (w4aVar.V && !w4aVar.W && w4aVar.z != null && w4aVar.p0) {
                        w4aVar.o0 = true;
                        w4aVar.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                w4aVar.a();
                return;
        }
    }
}
