package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class gy9 implements Runnable {
    public final byte a;
    public final pz9 b;

    public gy9(pz9 pz9Var, byte b) {
        this.a = b;
        this.b = pz9Var;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        long j;
        boolean z3;
        boolean z4;
        String str;
        Surface surface;
        oz9 oz9Var;
        byte b = this.a;
        byte b2 = 2;
        pz9 pz9Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new gy9(pz9Var, (byte) 1));
                return;
            case 1:
                jy9.a0.remove(pz9Var);
                return;
            case 2:
                g11 g11Var = pz9Var.e;
                ArrayDeque arrayDeque = pz9Var.j;
                if (!pz9Var.h && pz9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    oz9 oz9Var2 = pz9Var.g;
                    if (oz9Var2 != null && oz9Var2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        pz9Var.p = -1L;
                    } else {
                        j2 = pz9Var.p;
                        if (j2 < 0) {
                            pz9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != pz9Var.o) {
                        pz9Var.o = z2;
                        pz9Var.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        pz9Var.a("video ".concat(str));
                        b94 b94Var = pz9Var.f;
                        if (z2 && (oz9Var = pz9Var.g) != null) {
                            surface = oz9Var.getSurface();
                        } else {
                            surface = null;
                        }
                        b94Var.r1(surface);
                        g11Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        g11Var.E = b2;
                    }
                    int l0 = pz9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        pz9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = pz9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, pz9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (pz9Var.f.h() == 3 && pz9Var.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = pz9Var.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        g11Var.p = j;
                        boolean z5 = g11Var.q;
                        g11Var.q = z3;
                        if (z3 && !g11Var.t) {
                            g11Var.t = true;
                            g11Var.B();
                        }
                        if (g11Var.c != 4 && g11Var.g < 0 && g11Var.f >= 0) {
                            if (z3) {
                                g11Var.u = false;
                            } else if (g11Var.t && !g11Var.h && !g11Var.u) {
                                g11Var.h = true;
                                g11Var.i++;
                                v01 v01Var = g11Var.a;
                                StringBuilder o = js8.o(j, "stall at ", ", buffered to ");
                                o.append(g11Var.f);
                                v01Var.a(o.toString());
                                g11Var.E();
                                g11Var.j();
                                g11Var.w();
                            }
                            if (z3 && !z5 && g11Var.h) {
                                g11Var.h = false;
                            }
                            g11Var.E();
                            g11Var.j();
                            g11Var.w();
                        } else {
                            g11Var.E();
                        }
                    }
                    pz9Var.b.postDelayed(pz9Var.n, 100L);
                    return;
                }
                return;
            default:
                if (!pz9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(jo8.c.a, 144179200);
                    oe3.a(200, 0, "bufferForPlaybackMs", "0");
                    oe3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    oe3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    oe3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    oe3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    oe3.a(200, 0, "bufferForPlaybackMs", "0");
                    oe3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    oe3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    oe3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    oe3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    oe3 oe3Var = new oe3(new kg0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    Context context = a.b;
                    o84 o84Var = new o84(context, new re3(new ye3(a.b), (byte) 4), new j10(context, (byte) 1));
                    Looper looper = pz9Var.a.getLooper();
                    p5f.p(!o84Var.A);
                    looper.getClass();
                    o84Var.i = looper;
                    o84Var.b(oe3Var);
                    b94 a = o84Var.a();
                    pz9Var.f = a;
                    a.i0(new y00(3, 0, 1, 1, false, 0, true), false);
                    pz9Var.f.R(pz9Var.i);
                    pz9Var.f.m.a(new j40(pz9Var, (byte) 2));
                    oz9 oz9Var3 = pz9Var.g;
                    if (oz9Var3 != null && pz9Var.o) {
                        pz9Var.f.r1(oz9Var3.getSurface());
                    }
                    pz9Var.f.V(true);
                    g11 g11Var2 = pz9Var.e;
                    if (g11Var2.c == 0) {
                        g11Var2.a.a("start");
                        g11Var2.y();
                    }
                    pz9Var.b.postDelayed(pz9Var.n, 100L);
                    return;
                }
                return;
        }
    }
}
