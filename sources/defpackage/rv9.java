package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class rv9 implements Runnable {
    public final byte a;
    public final bx9 b;

    public rv9(bx9 bx9Var, byte b) {
        this.a = b;
        this.b = bx9Var;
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
        ax9 ax9Var;
        byte b = this.a;
        byte b2 = 2;
        bx9 bx9Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new rv9(bx9Var, (byte) 1));
                return;
            case 1:
                uv9.a0.remove(bx9Var);
                return;
            case 2:
                v01 v01Var = bx9Var.e;
                ArrayDeque arrayDeque = bx9Var.j;
                if (!bx9Var.h && bx9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    ax9 ax9Var2 = bx9Var.g;
                    if (ax9Var2 != null && ax9Var2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        bx9Var.p = -1L;
                    } else {
                        j2 = bx9Var.p;
                        if (j2 < 0) {
                            bx9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != bx9Var.o) {
                        bx9Var.o = z2;
                        bx9Var.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        bx9Var.c("video ".concat(str));
                        t84 t84Var = bx9Var.f;
                        if (z2 && (ax9Var = bx9Var.g) != null) {
                            surface = ax9Var.getSurface();
                        } else {
                            surface = null;
                        }
                        t84Var.r1(surface);
                        v01Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        v01Var.E = b2;
                    }
                    int l0 = bx9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        bx9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = bx9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, bx9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (bx9Var.f.h() == 3 && bx9Var.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = bx9Var.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        v01Var.p = j;
                        boolean z5 = v01Var.q;
                        v01Var.q = z3;
                        if (z3 && !v01Var.t) {
                            v01Var.t = true;
                            v01Var.B();
                        }
                        if (v01Var.c != 4 && v01Var.g < 0 && v01Var.f >= 0) {
                            if (z3) {
                                v01Var.u = false;
                            } else if (v01Var.t && !v01Var.h && !v01Var.u) {
                                v01Var.h = true;
                                v01Var.i++;
                                k01 k01Var = v01Var.a;
                                StringBuilder o = op8.o(j, "stall at ", ", buffered to ");
                                o.append(v01Var.f);
                                k01Var.c(o.toString());
                                v01Var.E();
                                v01Var.j();
                                v01Var.w();
                            }
                            if (z3 && !z5 && v01Var.h) {
                                v01Var.h = false;
                            }
                            v01Var.E();
                            v01Var.j();
                            v01Var.w();
                        } else {
                            v01Var.E();
                        }
                    }
                    bx9Var.b.postDelayed(bx9Var.n, 100L);
                    return;
                }
                return;
            default:
                if (!bx9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(ol8.c.a, 144179200);
                    de3.a(200, 0, "bufferForPlaybackMs", "0");
                    de3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    de3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    de3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    de3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    de3.a(200, 0, "bufferForPlaybackMs", "0");
                    de3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    de3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    de3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    de3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    de3 de3Var = new de3(new zf0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    Context context = a.b;
                    g84 g84Var = new g84(context, new ge3(new ne3(a.b), (byte) 4), new y00(context, (byte) 1));
                    Looper looper = bx9Var.a.getLooper();
                    w2f.p(!g84Var.A);
                    looper.getClass();
                    g84Var.i = looper;
                    g84Var.b(de3Var);
                    t84 a = g84Var.a();
                    bx9Var.f = a;
                    a.i0(new n00(3, 0, 1, 1, false, 0, true), false);
                    bx9Var.f.R(bx9Var.i);
                    bx9Var.f.m.a(new y30(bx9Var, (byte) 2));
                    ax9 ax9Var3 = bx9Var.g;
                    if (ax9Var3 != null && bx9Var.o) {
                        bx9Var.f.r1(ax9Var3.getSurface());
                    }
                    bx9Var.f.V(true);
                    v01 v01Var2 = bx9Var.e;
                    if (v01Var2.c == 0) {
                        v01Var2.a.c("start");
                        v01Var2.y();
                    }
                    bx9Var.b.postDelayed(bx9Var.n, 100L);
                    return;
                }
                return;
        }
    }
}
