package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class cv9 implements Runnable {
    public final byte a;
    public final ov9 b;

    public cv9(ov9 ov9Var, byte b) {
        this.a = b;
        this.b = ov9Var;
    }

    @Override
    public final void run() {
        ew9 ew9Var;
        byte b = this.a;
        ov9 ov9Var = this.b;
        switch (b) {
            case 0:
                ov9Var.V = false;
                ov9Var.f();
                qv9 qv9Var = ov9Var.w;
                if (qv9Var != null) {
                    long r = qv9Var.r();
                    ew9 ew9Var2 = ov9Var.v;
                    if (ew9Var2 != null && r != Long.MAX_VALUE) {
                        ew9Var2.A = Math.max(0L, r) * 1000;
                        Handler handler = ew9Var2.E;
                        if (handler != null) {
                            handler.removeCallbacks(ew9Var2.d1);
                        }
                    }
                }
                ArrayList P = ov9Var.P();
                qv9 qv9Var2 = ov9Var.w;
                if (qv9Var2 != null) {
                    qv9Var2.w();
                    ov9Var.w = null;
                }
                ov9Var.Z = false;
                ox9 ox9Var = (ox9) ov9Var.k.b;
                ox9Var.i.post(new ax9(ox9Var, (byte) 3));
                ov9Var.m(P);
                return;
            case 1:
                ov9Var.K();
                return;
            case 2:
                ov9Var.r();
                return;
            case 3:
                int x = ov9Var.x();
                if (x != ov9Var.F0 && (ew9Var = ov9Var.v) != null) {
                    ov9Var.F0 = x;
                    ew9Var.X0 = x;
                    Handler handler2 = ew9Var.E;
                    if (ew9Var.W0 && handler2 != null) {
                        handler2.post(new sk7(ew9Var, x, (byte) 19));
                    }
                    rv9 rv9Var = ov9Var.j;
                    rv9Var.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                ov9Var.f0();
                return;
            case 5:
                ov9Var.e0 = true;
                Handler handler3 = ov9Var.n;
                if (handler3 != null) {
                    handler3.post(new cv9(ov9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                ov9Var.Z();
                return;
            case 7:
                qv9 qv9Var3 = ov9Var.x;
                if (ov9Var.V && !ov9Var.Z && qv9Var3 != null && ov9Var.w == qv9Var3) {
                    ov9Var.x = null;
                    ov9Var.R(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (ov9Var.V && !ov9Var.Z && !ov9Var.e0 && ov9Var.z != null) {
                    rv9 rv9Var2 = ov9Var.j;
                    rv9Var2.b("active camera first frame timeout: dualActive=" + ov9Var.n0 + ", captureFrames=" + ov9Var.b1 + ", retried=" + ov9Var.f0 + ", segmentElapsedMs=" + ov9.y(ov9Var.G0));
                    if (ov9Var.f0) {
                        ov9Var.R(new IllegalStateException("The camera delivered no frames"));
                        return;
                    }
                    ov9Var.f0 = true;
                    if (ov9Var.n0) {
                        ov9Var.z("active camera delivered no frames", null, false);
                        return;
                    } else {
                        ov9Var.j("active camera delivered no frames", null);
                        return;
                    }
                }
                return;
            default:
                if (ov9Var.n0 && ov9Var.M > 0.0f) {
                    if (ov9Var.V && !ov9Var.W && ov9Var.z != null && ov9Var.p0) {
                        ov9Var.o0 = true;
                        ov9Var.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                ov9Var.a();
                return;
        }
    }
}
