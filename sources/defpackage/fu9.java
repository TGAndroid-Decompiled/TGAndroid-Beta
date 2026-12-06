package defpackage;

import android.os.Handler;
public final class fu9 implements Runnable {
    public final byte a;
    public final qu9 b;

    public fu9(qu9 qu9Var, byte b) {
        this.a = b;
        this.b = qu9Var;
    }

    @Override
    public final void run() {
        zu9 zu9Var;
        byte b = this.a;
        qu9 qu9Var = this.b;
        switch (b) {
            case 0:
                qu9Var.U = false;
                qu9Var.f();
                tu9 tu9Var = qu9Var.w;
                if (tu9Var != null) {
                    long p = tu9Var.p();
                    zu9 zu9Var2 = qu9Var.v;
                    if (zu9Var2 != null && p != Long.MAX_VALUE) {
                        zu9Var2.q = Math.max(0L, p) * 1000;
                        Handler handler = zu9Var2.u;
                        if (handler != null) {
                            handler.removeCallbacks(zu9Var2.y0);
                        }
                    }
                }
                qu9Var.k();
                tu9 tu9Var2 = qu9Var.w;
                if (tu9Var2 != null) {
                    tu9Var2.u();
                    qu9Var.w = null;
                }
                qu9Var.Y = false;
                jw9 jw9Var = (jw9) qu9Var.k.b;
                jw9Var.i.post(new uv9(jw9Var, (byte) 3));
                return;
            case 1:
                qu9Var.H();
                return;
            case 2:
                qu9Var.r();
                return;
            case 3:
                int x = qu9Var.x();
                if (x != qu9Var.D0 && (zu9Var = qu9Var.v) != null) {
                    qu9Var.D0 = x;
                    zu9Var.s0 = x;
                    Handler handler2 = zu9Var.u;
                    if (zu9Var.r0 && handler2 != null) {
                        handler2.post(new ej7(zu9Var, x, (byte) 18));
                    }
                    uu9 uu9Var = qu9Var.j;
                    uu9Var.b("display rotation applied: degrees=" + x);
                    return;
                }
                return;
            case 4:
                qu9Var.c0();
                return;
            case 5:
                qu9Var.d0 = true;
                Handler handler3 = qu9Var.n;
                if (handler3 != null) {
                    handler3.post(new fu9(qu9Var, (byte) 6));
                    return;
                }
                return;
            case 6:
                qu9Var.W();
                return;
            case 7:
                tu9 tu9Var3 = qu9Var.x;
                if (qu9Var.U && !qu9Var.Y && tu9Var3 != null && qu9Var.w == tu9Var3) {
                    qu9Var.x = null;
                    qu9Var.N(new IllegalStateException("Timed out waiting for synchronized audio and video start"));
                    return;
                }
                return;
            case 8:
                if (qu9Var.U && !qu9Var.Y && !qu9Var.d0 && qu9Var.z != null) {
                    uu9 uu9Var2 = qu9Var.j;
                    uu9Var2.b("active camera first frame timeout: dualActive=" + qu9Var.m0 + ", captureFrames=" + qu9Var.Z0 + ", retried=" + qu9Var.e0 + ", segmentElapsedMs=" + qu9.y(qu9Var.E0));
                    if (!qu9Var.e0) {
                        qu9Var.e0 = true;
                        if (qu9Var.m0) {
                            qu9Var.z("active camera delivered no frames", null, false);
                            return;
                        } else {
                            qu9Var.j("active camera delivered no frames", null);
                            return;
                        }
                    }
                    return;
                }
                return;
            default:
                if (qu9Var.m0 && qu9Var.M > 0.0f) {
                    if (qu9Var.U && !qu9Var.V && qu9Var.z != null && qu9Var.n0) {
                        qu9Var.w("zoom requested", null, 5);
                        return;
                    }
                    return;
                }
                qu9Var.a();
                return;
        }
    }
}
