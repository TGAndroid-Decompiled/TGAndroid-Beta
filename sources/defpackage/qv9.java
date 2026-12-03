package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class qv9 implements Runnable {
    public final byte a;
    public final ax9 b;

    public qv9(ax9 ax9Var, byte b) {
        this.a = b;
        this.b = ax9Var;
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
        zw9 zw9Var;
        byte b = this.a;
        byte b2 = 2;
        ax9 ax9Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new qv9(ax9Var, (byte) 1));
                return;
            case 1:
                tv9.a0.remove(ax9Var);
                return;
            case 2:
                v01 v01Var = ax9Var.e;
                ArrayDeque arrayDeque = ax9Var.j;
                if (!ax9Var.h && ax9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    zw9 zw9Var2 = ax9Var.g;
                    if (zw9Var2 != null && zw9Var2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        ax9Var.p = -1L;
                    } else {
                        j2 = ax9Var.p;
                        if (j2 < 0) {
                            ax9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != ax9Var.o) {
                        ax9Var.o = z2;
                        ax9Var.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        ax9Var.c("video ".concat(str));
                        t84 t84Var = ax9Var.f;
                        if (z2 && (zw9Var = ax9Var.g) != null) {
                            surface = zw9Var.getSurface();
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
                    int l0 = ax9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        ax9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = ax9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, ax9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (ax9Var.f.h() == 3 && ax9Var.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = ax9Var.q;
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
                                StringBuilder o = np8.o(j, "stall at ", ", buffered to ");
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
                    ax9Var.b.postDelayed(ax9Var.n, 100L);
                    return;
                }
                return;
            default:
                if (!ax9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(nl8.c.a, 144179200);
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
                    Looper looper = ax9Var.a.getLooper();
                    v2f.p(!g84Var.A);
                    looper.getClass();
                    g84Var.i = looper;
                    g84Var.b(de3Var);
                    t84 a = g84Var.a();
                    ax9Var.f = a;
                    a.i0(new n00(3, 0, 1, 1, false, 0, true), false);
                    ax9Var.f.R(ax9Var.i);
                    ax9Var.f.m.a(new y30(ax9Var, (byte) 2));
                    zw9 zw9Var3 = ax9Var.g;
                    if (zw9Var3 != null && ax9Var.o) {
                        ax9Var.f.r1(zw9Var3.getSurface());
                    }
                    ax9Var.f.V(true);
                    v01 v01Var2 = ax9Var.e;
                    if (v01Var2.c == 0) {
                        v01Var2.a.c("start");
                        v01Var2.y();
                    }
                    ax9Var.b.postDelayed(ax9Var.n, 100L);
                    return;
                }
                return;
        }
    }
}
