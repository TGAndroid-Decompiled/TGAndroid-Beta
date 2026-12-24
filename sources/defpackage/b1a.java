package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class b1a implements Runnable {
    public final byte a;
    public final k2a b;

    public b1a(k2a k2aVar, byte b) {
        this.a = b;
        this.b = k2aVar;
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
        j2a j2aVar;
        byte b = this.a;
        byte b2 = 2;
        k2a k2aVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new b1a(k2aVar, (byte) 1));
                return;
            case 1:
                e1a.a0.remove(k2aVar);
                return;
            case 2:
                d11 d11Var = k2aVar.e;
                ArrayDeque arrayDeque = k2aVar.j;
                if (!k2aVar.h && k2aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    j2a j2aVar2 = k2aVar.g;
                    if (j2aVar2 != null && j2aVar2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        k2aVar.p = -1L;
                    } else {
                        j2 = k2aVar.p;
                        if (j2 < 0) {
                            k2aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != k2aVar.o) {
                        k2aVar.o = z2;
                        k2aVar.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        k2aVar.a("video ".concat(str));
                        o94 o94Var = k2aVar.f;
                        if (z2 && (j2aVar = k2aVar.g) != null) {
                            surface = j2aVar.getSurface();
                        } else {
                            surface = null;
                        }
                        o94Var.r1(surface);
                        d11Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        d11Var.E = b2;
                    }
                    int l0 = k2aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        k2aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = k2aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, k2aVar.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (k2aVar.f.h() == 3 && k2aVar.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = k2aVar.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        d11Var.p = j;
                        boolean z5 = d11Var.q;
                        d11Var.q = z3;
                        if (z3 && !d11Var.t) {
                            d11Var.t = true;
                            d11Var.B();
                        }
                        if (d11Var.c != 4 && d11Var.g < 0 && d11Var.f >= 0) {
                            if (z3) {
                                d11Var.u = false;
                            } else if (d11Var.t && !d11Var.h && !d11Var.u) {
                                d11Var.h = true;
                                d11Var.i++;
                                s01 s01Var = d11Var.a;
                                StringBuilder o = vu8.o(j, "stall at ", ", buffered to ");
                                o.append(d11Var.f);
                                s01Var.a(o.toString());
                                d11Var.E();
                                d11Var.j();
                                d11Var.w();
                            }
                            if (z3 && !z5 && d11Var.h) {
                                d11Var.h = false;
                            }
                            d11Var.E();
                            d11Var.j();
                            d11Var.w();
                        } else {
                            d11Var.E();
                        }
                    }
                    k2aVar.b.postDelayed(k2aVar.n, 100L);
                    return;
                }
                return;
            default:
                if (!k2aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(vq8.c.a, 144179200);
                    we3.a(200, 0, "bufferForPlaybackMs", "0");
                    we3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    we3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    we3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    we3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    we3.a(200, 0, "bufferForPlaybackMs", "0");
                    we3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    we3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    we3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    we3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    we3 we3Var = new we3(new lg0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    Context context = a.b;
                    b94 b94Var = new b94(context, new ze3(new gf3(a.b), (byte) 4), new j10(context, (byte) 1));
                    Looper looper = k2aVar.a.getLooper();
                    vaf.p(!b94Var.A);
                    looper.getClass();
                    b94Var.i = looper;
                    b94Var.b(we3Var);
                    o94 a = b94Var.a();
                    k2aVar.f = a;
                    a.i0(new z00(3, 0, 1, 1, false, 0, true), false);
                    k2aVar.f.R(k2aVar.i);
                    k2aVar.f.m.a(new j40(k2aVar, (byte) 2));
                    j2a j2aVar3 = k2aVar.g;
                    if (j2aVar3 != null && k2aVar.o) {
                        k2aVar.f.r1(j2aVar3.getSurface());
                    }
                    k2aVar.f.V(true);
                    d11 d11Var2 = k2aVar.e;
                    if (d11Var2.c == 0) {
                        d11Var2.a.a("start");
                        d11Var2.y();
                    }
                    k2aVar.b.postDelayed(k2aVar.n, 100L);
                    return;
                }
                return;
        }
    }
}
