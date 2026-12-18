package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class c3a implements Runnable {
    public final byte a;
    public final o3a b;

    public c3a(o3a o3aVar, byte b) {
        this.a = b;
        this.b = o3aVar;
    }

    @Override
    public final void run() {
        g4a g4aVar;
        byte b = this.a;
        o3a o3aVar = this.b;
        switch (b) {
            case 0:
                o3aVar.V = false;
                o3aVar.f();
                q3a q3aVar = o3aVar.w;
                if (q3aVar != null) {
                    long r = q3aVar.r();
                    g4a g4aVar2 = o3aVar.v;
                    if (g4aVar2 != null && r != Long.MAX_VALUE) {
                        g4aVar2.A = Math.max(0L, r) * 1000;
                        Handler handler = g4aVar2.E;
                        if (handler != null) {
                            handler.removeCallbacks(g4aVar2.d1);
                        }
                    }
                }
                ArrayList N = o3aVar.N();
                q3a q3aVar2 = o3aVar.w;
                if (q3aVar2 != null) {
                    q3aVar2.w();
                    o3aVar.w = null;
                }
                o3aVar.Z = false;
                r5a r5aVar = (r5a) o3aVar.k.b;
                r5aVar.i.post(new c5a(r5aVar, (byte) 3));
                o3aVar.m(N);
                return;
            case 1:
                o3aVar.I();
                return;
            case 2:
                o3aVar.r();
                return;
            case 3:
                int x = o3aVar.x();
                if (x != o3aVar.E0 && (g4aVar = o3aVar.v) != null) {
                    o3aVar.E0 = x;
                    g4aVar.X0 = x;
                    Handler handler2 = g4aVar.E;
                    if (g4aVar.W0 && handler2 != null) {
                        handler2.post(new do7(g4aVar, x, (byte) 19));
                    }
                    r3a r3aVar = o3aVar.j;
                    r3aVar.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                o3aVar.d0();
                return;
            case 5:
                o3aVar.e0 = true;
                Handler handler3 = o3aVar.n;
                if (handler3 != null) {
                    handler3.post(new c3a(o3aVar, (byte) 6));
                    return;
                }
                return;
            case 6:
                o3aVar.X();
                return;
            case 7:
                q3a q3aVar3 = o3aVar.x;
                if (o3aVar.V && !o3aVar.Z && q3aVar3 != null && o3aVar.w == q3aVar3) {
                    o3aVar.x = null;
                    o3aVar.P(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (o3aVar.V && !o3aVar.Z && !o3aVar.e0 && o3aVar.z != null) {
                    r3a r3aVar2 = o3aVar.j;
                    r3aVar2.b("active camera first frame timeout: dualActive=" + o3aVar.n0 + ", captureFrames=" + o3aVar.a1 + ", retried=" + o3aVar.f0 + ", segmentElapsedMs=" + o3a.y(o3aVar.F0));
                    if (!o3aVar.f0) {
                        o3aVar.f0 = true;
                        if (o3aVar.n0) {
                            o3aVar.z("active camera delivered no frames", null, false);
                            return;
                        } else {
                            o3aVar.j("active camera delivered no frames", null);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (o3aVar.n0 && o3aVar.M > 0.0f) {
                    if (o3aVar.V && !o3aVar.W && o3aVar.z != null && o3aVar.o0) {
                        o3aVar.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                o3aVar.a();
                return;
        }
    }
}
