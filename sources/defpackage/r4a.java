package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class r4a implements Runnable {
    public final byte a;
    public final d5a b;

    public r4a(d5a d5aVar, byte b) {
        this.a = b;
        this.b = d5aVar;
    }

    @Override
    public final void run() {
        v5a v5aVar;
        byte b = this.a;
        d5a d5aVar = this.b;
        switch (b) {
            case 0:
                d5aVar.V = false;
                d5aVar.f();
                f5a f5aVar = d5aVar.w;
                if (f5aVar != null) {
                    long r = f5aVar.r();
                    v5a v5aVar2 = d5aVar.v;
                    if (v5aVar2 != null && r != Long.MAX_VALUE) {
                        v5aVar2.A = Math.max(0L, r) * 1000;
                        Handler handler = v5aVar2.E;
                        if (handler != null) {
                            handler.removeCallbacks(v5aVar2.d1);
                        }
                    }
                }
                ArrayList N = d5aVar.N();
                f5a f5aVar2 = d5aVar.w;
                if (f5aVar2 != null) {
                    f5aVar2.w();
                    d5aVar.w = null;
                }
                d5aVar.Z = false;
                f7a f7aVar = (f7a) d5aVar.k.b;
                f7aVar.i.post(new r6a(f7aVar, (byte) 3));
                d5aVar.m(N);
                return;
            case 1:
                d5aVar.I();
                return;
            case 2:
                d5aVar.r();
                return;
            case 3:
                int x = d5aVar.x();
                if (x != d5aVar.E0 && (v5aVar = d5aVar.v) != null) {
                    d5aVar.E0 = x;
                    v5aVar.X0 = x;
                    Handler handler2 = v5aVar.E;
                    if (v5aVar.W0 && handler2 != null) {
                        handler2.post(new ds7(v5aVar, x, (byte) 19));
                    }
                    g5a g5aVar = d5aVar.j;
                    g5aVar.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                d5aVar.d0();
                return;
            case 5:
                d5aVar.e0 = true;
                Handler handler3 = d5aVar.n;
                if (handler3 != null) {
                    handler3.post(new r4a(d5aVar, (byte) 6));
                    return;
                }
                return;
            case 6:
                d5aVar.X();
                return;
            case 7:
                f5a f5aVar3 = d5aVar.x;
                if (d5aVar.V && !d5aVar.Z && f5aVar3 != null && d5aVar.w == f5aVar3) {
                    d5aVar.x = null;
                    d5aVar.P(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (d5aVar.V && !d5aVar.Z && !d5aVar.e0 && d5aVar.z != null) {
                    g5a g5aVar2 = d5aVar.j;
                    g5aVar2.b("active camera first frame timeout: dualActive=" + d5aVar.n0 + ", captureFrames=" + d5aVar.a1 + ", retried=" + d5aVar.f0 + ", segmentElapsedMs=" + d5a.y(d5aVar.F0));
                    if (!d5aVar.f0) {
                        d5aVar.f0 = true;
                        if (d5aVar.n0) {
                            d5aVar.z("active camera delivered no frames", null, false);
                            return;
                        } else {
                            d5aVar.j("active camera delivered no frames", null);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (d5aVar.n0 && d5aVar.M > 0.0f) {
                    if (d5aVar.V && !d5aVar.W && d5aVar.z != null && d5aVar.o0) {
                        d5aVar.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                d5aVar.a();
                return;
        }
    }
}
