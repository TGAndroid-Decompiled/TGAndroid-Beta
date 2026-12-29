package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class k0a implements Runnable {
    public final byte a;
    public final p1a b;

    public k0a(p1a p1aVar, byte b) {
        this.a = b;
        this.b = p1aVar;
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
        o1a o1aVar;
        byte b = this.a;
        byte b2 = 2;
        p1a p1aVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new k0a(p1aVar, (byte) 1));
                return;
            case 1:
                m0a.d0.remove(p1aVar);
                return;
            case 2:
                p11 p11Var = p1aVar.e;
                ArrayDeque arrayDeque = p1aVar.j;
                if (!p1aVar.h && p1aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    o1a o1aVar2 = p1aVar.g;
                    if (o1aVar2 != null && o1aVar2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        p1aVar.p = -1L;
                    } else {
                        j2 = p1aVar.p;
                        if (j2 < 0) {
                            p1aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != p1aVar.o) {
                        p1aVar.o = z2;
                        p1aVar.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        p1aVar.a("video ".concat(str));
                        fa4 fa4Var = p1aVar.f;
                        if (z2 && (o1aVar = p1aVar.g) != null) {
                            surface = o1aVar.getSurface();
                        } else {
                            surface = null;
                        }
                        fa4Var.u1(surface);
                        p11Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        p11Var.E = b2;
                    }
                    int l0 = p1aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        p1aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = p1aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, p1aVar.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (p1aVar.f.h() == 3 && p1aVar.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = p1aVar.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        p11Var.p = j;
                        boolean z5 = p11Var.q;
                        p11Var.q = z3;
                        if (z3 && !p11Var.t) {
                            p11Var.t = true;
                            p11Var.B();
                        }
                        if (p11Var.c != 4 && p11Var.g < 0 && p11Var.f >= 0) {
                            if (z3) {
                                p11Var.u = false;
                            } else if (p11Var.t && !p11Var.h && !p11Var.u) {
                                p11Var.h = true;
                                p11Var.i++;
                                e11 e11Var = p11Var.a;
                                StringBuilder o = nu8.o(j, "stall at ", ", buffered to ");
                                o.append(p11Var.f);
                                e11Var.a(o.toString());
                                p11Var.E();
                                p11Var.j();
                                p11Var.w();
                            }
                            if (z3 && !z5 && p11Var.h) {
                                p11Var.h = false;
                            }
                            p11Var.E();
                            p11Var.j();
                            p11Var.w();
                        } else {
                            p11Var.E();
                        }
                    }
                    p1aVar.b.postDelayed(p1aVar.n, 100L);
                    return;
                }
                return;
            default:
                if (!p1aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(mq8.c.a, 144179200);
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
                    we3 we3Var = new we3(new bh0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    p94 p94Var = new p94(a.b, new if3(a.b));
                    Looper looper = p1aVar.a.getLooper();
                    wyh.q(!p94Var.A);
                    looper.getClass();
                    p94Var.i = looper;
                    p94Var.c(we3Var);
                    fa4 a = p94Var.a();
                    p1aVar.f = a;
                    a.i0(new n10(3, 0, 1, 1, false, 0, true), false);
                    p1aVar.f.R(p1aVar.i);
                    p1aVar.f.m.a(new c50(p1aVar, (byte) 2));
                    o1a o1aVar3 = p1aVar.g;
                    if (o1aVar3 != null && p1aVar.o) {
                        p1aVar.f.u1(o1aVar3.getSurface());
                    }
                    p1aVar.f.V(true);
                    p11 p11Var2 = p1aVar.e;
                    if (p11Var2.c == 0) {
                        p11Var2.a.a("start");
                        p11Var2.y();
                    }
                    p1aVar.b.postDelayed(p1aVar.n, 100L);
                    return;
                }
                return;
        }
    }
}
