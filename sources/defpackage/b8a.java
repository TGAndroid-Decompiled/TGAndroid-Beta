package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class b8a implements Runnable {
    public final byte a;
    public final l9a b;

    public b8a(l9a l9aVar, byte b) {
        this.a = b;
        this.b = l9aVar;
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
        k9a k9aVar;
        byte b = this.a;
        byte b2 = 2;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                an.h3(new b8a(l9aVar, (byte) 1));
                return;
            case 1:
                e8a.d0.remove(l9aVar);
                return;
            case 2:
                q21 q21Var = l9aVar.e;
                ArrayDeque arrayDeque = l9aVar.j;
                if (!l9aVar.h && l9aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    k9a k9aVar2 = l9aVar.g;
                    if (k9aVar2 != null && k9aVar2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        l9aVar.p = -1L;
                    } else {
                        j2 = l9aVar.p;
                        if (j2 < 0) {
                            l9aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != l9aVar.o) {
                        l9aVar.o = z2;
                        l9aVar.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        l9aVar.a("video ".concat(str));
                        td4 td4Var = l9aVar.f;
                        if (z2 && (k9aVar = l9aVar.g) != null) {
                            surface = k9aVar.getSurface();
                        } else {
                            surface = null;
                        }
                        td4Var.u1(surface);
                        q21Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        q21Var.E = b2;
                    }
                    int l0 = l9aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        l9aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = l9aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, l9aVar.f.j()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (l9aVar.f.h() == 3 && l9aVar.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = l9aVar.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        q21Var.p = j;
                        boolean z5 = q21Var.q;
                        q21Var.q = z3;
                        if (z3 && !q21Var.t) {
                            q21Var.t = true;
                            q21Var.B();
                        }
                        if (q21Var.c != 4 && q21Var.g < 0 && q21Var.f >= 0) {
                            if (z3) {
                                q21Var.u = false;
                            } else if (q21Var.t && !q21Var.h && !q21Var.u) {
                                q21Var.h = true;
                                q21Var.i++;
                                f21 f21Var = q21Var.a;
                                StringBuilder o = g19.o(j, "stall at ", ", buffered to ");
                                o.append(q21Var.f);
                                f21Var.a(o.toString());
                                q21Var.E();
                                q21Var.j();
                                q21Var.w();
                            }
                            if (z3 && !z5 && q21Var.h) {
                                q21Var.h = false;
                            }
                            q21Var.E();
                            q21Var.j();
                            q21Var.w();
                        } else {
                            q21Var.E();
                        }
                    }
                    l9aVar.b.postDelayed(l9aVar.n, 100L);
                    return;
                }
                return;
            default:
                if (!l9aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(ex8.c.a, 144179200);
                    qh3.a(200, 0, "bufferForPlaybackMs", "0");
                    qh3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    qh3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    qh3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    qh3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    qh3.a(200, 0, "bufferForPlaybackMs", "0");
                    qh3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    qh3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    qh3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    qh3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    qh3 qh3Var = new qh3(new uh0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    dd4 dd4Var = new dd4(a.b, new bi3(a.b));
                    Looper looper = l9aVar.a.getLooper();
                    i4h.q(!dd4Var.A);
                    looper.getClass();
                    dd4Var.i = looper;
                    dd4Var.c(qh3Var);
                    td4 a = dd4Var.a();
                    l9aVar.f = a;
                    a.i0(new c20(3, 0, 1, 1, false, 0, true), false);
                    l9aVar.f.R(l9aVar.i);
                    l9aVar.f.m.a(new r50(l9aVar, (byte) 2));
                    k9a k9aVar3 = l9aVar.g;
                    if (k9aVar3 != null && l9aVar.o) {
                        l9aVar.f.u1(k9aVar3.getSurface());
                    }
                    l9aVar.f.V(true);
                    q21 q21Var2 = l9aVar.e;
                    if (q21Var2.c == 0) {
                        q21Var2.a.a("start");
                        q21Var2.y();
                    }
                    l9aVar.b.postDelayed(l9aVar.n, 100L);
                    return;
                }
                return;
        }
    }
}
