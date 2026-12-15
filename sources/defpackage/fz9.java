package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class fz9 implements Runnable {
    public final byte a;
    public final o0a b;

    public fz9(o0a o0aVar, byte b) {
        this.a = b;
        this.b = o0aVar;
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
        n0a n0aVar;
        byte b = this.a;
        byte b2 = 2;
        o0a o0aVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new fz9(o0aVar, (byte) 1));
                return;
            case 1:
                iz9.a0.remove(o0aVar);
                return;
            case 2:
                g11 g11Var = o0aVar.e;
                ArrayDeque arrayDeque = o0aVar.j;
                if (!o0aVar.h && o0aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    n0a n0aVar2 = o0aVar.g;
                    if (n0aVar2 != null && n0aVar2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        o0aVar.p = -1L;
                    } else {
                        j2 = o0aVar.p;
                        if (j2 < 0) {
                            o0aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != o0aVar.o) {
                        o0aVar.o = z2;
                        o0aVar.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        o0aVar.a("video ".concat(str));
                        q94 q94Var = o0aVar.f;
                        if (z2 && (n0aVar = o0aVar.g) != null) {
                            surface = n0aVar.getSurface();
                        } else {
                            surface = null;
                        }
                        q94Var.r1(surface);
                        g11Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        g11Var.E = b2;
                    }
                    int l0 = o0aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        o0aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = o0aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, o0aVar.f.n()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (o0aVar.f.h() == 3 && o0aVar.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = o0aVar.q;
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
                                StringBuilder o = ct8.o(j, "stall at ", ", buffered to ");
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
                    o0aVar.b.postDelayed(o0aVar.n, 100L);
                    return;
                }
                return;
            default:
                if (!o0aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(cp8.c.a, 144179200);
                    af3.a(200, 0, "bufferForPlaybackMs", "0");
                    af3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    af3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    af3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    af3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    af3.a(200, 0, "bufferForPlaybackMs", "0");
                    af3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    af3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    af3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    af3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    af3 af3Var = new af3(new lg0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    Context context = a.b;
                    d94 d94Var = new d94(context, new df3(new kf3(a.b), (byte) 4), new j10(context, (byte) 1));
                    Looper looper = o0aVar.a.getLooper();
                    k7f.p(!d94Var.A);
                    looper.getClass();
                    d94Var.i = looper;
                    d94Var.b(af3Var);
                    q94 a = d94Var.a();
                    o0aVar.f = a;
                    a.i0(new y00(3, 0, 1, 1, false, 0, true), false);
                    o0aVar.f.R(o0aVar.i);
                    o0aVar.f.m.a(new j40(o0aVar, (byte) 2));
                    n0a n0aVar3 = o0aVar.g;
                    if (n0aVar3 != null && o0aVar.o) {
                        o0aVar.f.r1(n0aVar3.getSurface());
                    }
                    o0aVar.f.V(true);
                    g11 g11Var2 = o0aVar.e;
                    if (g11Var2.c == 0) {
                        g11Var2.a.a("start");
                        g11Var2.y();
                    }
                    o0aVar.b.postDelayed(o0aVar.n, 100L);
                    return;
                }
                return;
        }
    }
}
