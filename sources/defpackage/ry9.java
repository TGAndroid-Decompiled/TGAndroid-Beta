package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class ry9 implements Runnable {
    public final byte a;
    public final wz9 b;

    public ry9(wz9 wz9Var, byte b) {
        this.a = b;
        this.b = wz9Var;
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
        vz9 vz9Var;
        byte b = this.a;
        byte b2 = 2;
        wz9 wz9Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new ry9(wz9Var, (byte) 1));
                return;
            case 1:
                ty9.d0.remove(wz9Var);
                return;
            case 2:
                o11 o11Var = wz9Var.e;
                ArrayDeque arrayDeque = wz9Var.j;
                if (!wz9Var.h && wz9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    vz9 vz9Var2 = wz9Var.g;
                    if (vz9Var2 != null && vz9Var2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        wz9Var.p = -1L;
                    } else {
                        j2 = wz9Var.p;
                        if (j2 < 0) {
                            wz9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != wz9Var.o) {
                        wz9Var.o = z2;
                        wz9Var.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        wz9Var.a("video ".concat(str));
                        ea4 ea4Var = wz9Var.f;
                        if (z2 && (vz9Var = wz9Var.g) != null) {
                            surface = vz9Var.getSurface();
                        } else {
                            surface = null;
                        }
                        ea4Var.u1(surface);
                        o11Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        o11Var.E = b2;
                    }
                    int l0 = wz9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        wz9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = wz9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, wz9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (wz9Var.f.h() == 3 && wz9Var.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = wz9Var.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        o11Var.p = j;
                        boolean z5 = o11Var.q;
                        o11Var.q = z3;
                        if (z3 && !o11Var.t) {
                            o11Var.t = true;
                            o11Var.B();
                        }
                        if (o11Var.c != 4 && o11Var.g < 0 && o11Var.f >= 0) {
                            if (z3) {
                                o11Var.u = false;
                            } else if (o11Var.t && !o11Var.h && !o11Var.u) {
                                o11Var.h = true;
                                o11Var.i++;
                                d11 d11Var = o11Var.a;
                                StringBuilder o = vs8.o(j, "stall at ", ", buffered to ");
                                o.append(o11Var.f);
                                d11Var.a(o.toString());
                                o11Var.E();
                                o11Var.j();
                                o11Var.w();
                            }
                            if (z3 && !z5 && o11Var.h) {
                                o11Var.h = false;
                            }
                            o11Var.E();
                            o11Var.j();
                            o11Var.w();
                        } else {
                            o11Var.E();
                        }
                    }
                    wz9Var.b.postDelayed(wz9Var.n, 100L);
                    return;
                }
                return;
            default:
                if (!wz9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(uo8.c.a, 144179200);
                    ve3.a(200, 0, "bufferForPlaybackMs", "0");
                    ve3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    ve3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    ve3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    ve3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    ve3.a(200, 0, "bufferForPlaybackMs", "0");
                    ve3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    ve3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    ve3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    ve3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    ve3 ve3Var = new ve3(new bh0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    o94 o94Var = new o94(a.b, new hf3(a.b));
                    Looper looper = wz9Var.a.getLooper();
                    evh.q(!o94Var.A);
                    looper.getClass();
                    o94Var.i = looper;
                    o94Var.c(ve3Var);
                    ea4 a = o94Var.a();
                    wz9Var.f = a;
                    a.i0(new n10(3, 0, 1, 1, false, 0, true), false);
                    wz9Var.f.R(wz9Var.i);
                    wz9Var.f.m.a(new c50(wz9Var, (byte) 2));
                    vz9 vz9Var3 = wz9Var.g;
                    if (vz9Var3 != null && wz9Var.o) {
                        wz9Var.f.u1(vz9Var3.getSurface());
                    }
                    wz9Var.f.V(true);
                    o11 o11Var2 = wz9Var.e;
                    if (o11Var2.c == 0) {
                        o11Var2.a.a("start");
                        o11Var2.y();
                    }
                    wz9Var.b.postDelayed(wz9Var.n, 100L);
                    return;
                }
                return;
        }
    }
}
