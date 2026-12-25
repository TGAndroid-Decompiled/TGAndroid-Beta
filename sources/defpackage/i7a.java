package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class i7a implements Runnable {
    public final byte a;
    public final s8a b;

    public i7a(s8a s8aVar, byte b) {
        this.a = b;
        this.b = s8aVar;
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
        r8a r8aVar;
        byte b = this.a;
        byte b2 = 2;
        s8a s8aVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new i7a(s8aVar, (byte) 1));
                return;
            case 1:
                l7a.d0.remove(s8aVar);
                return;
            case 2:
                u21 u21Var = s8aVar.e;
                ArrayDeque arrayDeque = s8aVar.j;
                if (!s8aVar.h && s8aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    r8a r8aVar2 = s8aVar.g;
                    if (r8aVar2 != null && r8aVar2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        s8aVar.p = -1L;
                    } else {
                        j2 = s8aVar.p;
                        if (j2 < 0) {
                            s8aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != s8aVar.o) {
                        s8aVar.o = z2;
                        s8aVar.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        s8aVar.a("video ".concat(str));
                        yd4 yd4Var = s8aVar.f;
                        if (z2 && (r8aVar = s8aVar.g) != null) {
                            surface = r8aVar.getSurface();
                        } else {
                            surface = null;
                        }
                        yd4Var.u1(surface);
                        u21Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        u21Var.E = b2;
                    }
                    int l0 = s8aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        s8aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = s8aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, s8aVar.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (s8aVar.f.h() == 3 && s8aVar.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = s8aVar.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        u21Var.p = j;
                        boolean z5 = u21Var.q;
                        u21Var.q = z3;
                        if (z3 && !u21Var.t) {
                            u21Var.t = true;
                            u21Var.B();
                        }
                        if (u21Var.c != 4 && u21Var.g < 0 && u21Var.f >= 0) {
                            if (z3) {
                                u21Var.u = false;
                            } else if (u21Var.t && !u21Var.h && !u21Var.u) {
                                u21Var.h = true;
                                u21Var.i++;
                                j21 j21Var = u21Var.a;
                                StringBuilder o = k09.o(j, "stall at ", ", buffered to ");
                                o.append(u21Var.f);
                                j21Var.a(o.toString());
                                u21Var.E();
                                u21Var.j();
                                u21Var.w();
                            }
                            if (z3 && !z5 && u21Var.h) {
                                u21Var.h = false;
                            }
                            u21Var.E();
                            u21Var.j();
                            u21Var.w();
                        } else {
                            u21Var.E();
                        }
                    }
                    s8aVar.b.postDelayed(s8aVar.n, 100L);
                    return;
                }
                return;
            default:
                if (!s8aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(jw8.c.a, 144179200);
                    wh3.a(200, 0, "bufferForPlaybackMs", "0");
                    wh3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    wh3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    wh3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    wh3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    wh3.a(200, 0, "bufferForPlaybackMs", "0");
                    wh3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    wh3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    wh3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    wh3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    wh3 wh3Var = new wh3(new xh0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    id4 id4Var = new id4(a.b, new ii3(a.b));
                    Looper looper = s8aVar.a.getLooper();
                    tjf.q(!id4Var.A);
                    looper.getClass();
                    id4Var.i = looper;
                    id4Var.c(wh3Var);
                    yd4 a = id4Var.a();
                    s8aVar.f = a;
                    a.i0(new e20(3, 0, 1, 1, false, 0, true), false);
                    s8aVar.f.R(s8aVar.i);
                    s8aVar.f.m.a(new t50(s8aVar, (byte) 2));
                    r8a r8aVar3 = s8aVar.g;
                    if (r8aVar3 != null && s8aVar.o) {
                        s8aVar.f.u1(r8aVar3.getSurface());
                    }
                    s8aVar.f.V(true);
                    u21 u21Var2 = s8aVar.e;
                    if (u21Var2.c == 0) {
                        u21Var2.a.a("start");
                        u21Var2.y();
                    }
                    s8aVar.b.postDelayed(s8aVar.n, 100L);
                    return;
                }
                return;
        }
    }
}
