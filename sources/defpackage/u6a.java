package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class u6a implements Runnable {
    public final byte a;
    public final d8a b;

    public u6a(d8a d8aVar, byte b) {
        this.a = b;
        this.b = d8aVar;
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
        c8a c8aVar;
        byte b = this.a;
        byte b2 = 2;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new u6a(d8aVar, (byte) 1));
                return;
            case 1:
                x6a.d0.remove(d8aVar);
                return;
            case 2:
                w11 w11Var = d8aVar.e;
                ArrayDeque arrayDeque = d8aVar.j;
                if (!d8aVar.h && d8aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    c8a c8aVar2 = d8aVar.g;
                    if (c8aVar2 != null && c8aVar2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        d8aVar.p = -1L;
                    } else {
                        j2 = d8aVar.p;
                        if (j2 < 0) {
                            d8aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != d8aVar.o) {
                        d8aVar.o = z2;
                        d8aVar.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        d8aVar.a("video ".concat(str));
                        vc4 vc4Var = d8aVar.f;
                        if (z2 && (c8aVar = d8aVar.g) != null) {
                            surface = c8aVar.getSurface();
                        } else {
                            surface = null;
                        }
                        vc4Var.u1(surface);
                        w11Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        w11Var.E = b2;
                    }
                    int l0 = d8aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        d8aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = d8aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, d8aVar.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (d8aVar.f.h() == 3 && d8aVar.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = d8aVar.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        w11Var.p = j;
                        boolean z5 = w11Var.q;
                        w11Var.q = z3;
                        if (z3 && !w11Var.t) {
                            w11Var.t = true;
                            w11Var.B();
                        }
                        if (w11Var.c != 4 && w11Var.g < 0 && w11Var.f >= 0) {
                            if (z3) {
                                w11Var.u = false;
                            } else if (w11Var.t && !w11Var.h && !w11Var.u) {
                                w11Var.h = true;
                                w11Var.i++;
                                l11 l11Var = w11Var.a;
                                StringBuilder o = wz8.o(j, "stall at ", ", buffered to ");
                                o.append(w11Var.f);
                                l11Var.a(o.toString());
                                w11Var.E();
                                w11Var.j();
                                w11Var.w();
                            }
                            if (z3 && !z5 && w11Var.h) {
                                w11Var.h = false;
                            }
                            w11Var.E();
                            w11Var.j();
                            w11Var.w();
                        } else {
                            w11Var.E();
                        }
                    }
                    d8aVar.b.postDelayed(d8aVar.n, 100L);
                    return;
                }
                return;
            default:
                if (!d8aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(wv8.c.a, 144179200);
                    ug3.a(200, 0, "bufferForPlaybackMs", "0");
                    ug3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    ug3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    ug3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    ug3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    ug3.a(200, 0, "bufferForPlaybackMs", "0");
                    ug3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    ug3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    ug3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    ug3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    ug3 ug3Var = new ug3(new wg0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    ec4 ec4Var = new ec4(a.b, new gh3(a.b));
                    Looper looper = d8aVar.a.getLooper();
                    nif.q(!ec4Var.A);
                    looper.getClass();
                    ec4Var.i = looper;
                    ec4Var.c(ug3Var);
                    vc4 a = ec4Var.a();
                    d8aVar.f = a;
                    a.i0(new e10(3, 0, 1, 1, false, 0, true), false);
                    d8aVar.f.R(d8aVar.i);
                    d8aVar.f.m.a(new t40(d8aVar, (byte) 2));
                    c8a c8aVar3 = d8aVar.g;
                    if (c8aVar3 != null && d8aVar.o) {
                        d8aVar.f.u1(c8aVar3.getSurface());
                    }
                    d8aVar.f.V(true);
                    w11 w11Var2 = d8aVar.e;
                    if (w11Var2.c == 0) {
                        w11Var2.a.a("start");
                        w11Var2.y();
                    }
                    d8aVar.b.postDelayed(d8aVar.n, 100L);
                    return;
                }
                return;
        }
    }
}
