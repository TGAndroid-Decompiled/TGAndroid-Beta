package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class i8a implements Runnable {
    public final byte a;
    public final s9a b;

    public i8a(s9a s9aVar, byte b) {
        this.a = b;
        this.b = s9aVar;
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
        r9a r9aVar;
        byte b = this.a;
        byte b2 = 2;
        s9a s9aVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new i8a(s9aVar, (byte) 1));
                return;
            case 1:
                l8a.d0.remove(s9aVar);
                return;
            case 2:
                w21 w21Var = s9aVar.e;
                ArrayDeque arrayDeque = s9aVar.j;
                if (!s9aVar.h && s9aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    r9a r9aVar2 = s9aVar.g;
                    if (r9aVar2 != null && r9aVar2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        s9aVar.p = -1L;
                    } else {
                        j2 = s9aVar.p;
                        if (j2 < 0) {
                            s9aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != s9aVar.o) {
                        s9aVar.o = z2;
                        s9aVar.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        s9aVar.a("video ".concat(str));
                        ae4 ae4Var = s9aVar.f;
                        if (z2 && (r9aVar = s9aVar.g) != null) {
                            surface = r9aVar.getSurface();
                        } else {
                            surface = null;
                        }
                        ae4Var.u1(surface);
                        w21Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        w21Var.E = b2;
                    }
                    int l0 = s9aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        s9aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = s9aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, s9aVar.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (s9aVar.f.h() == 3 && s9aVar.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = s9aVar.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        w21Var.p = j;
                        boolean z5 = w21Var.q;
                        w21Var.q = z3;
                        if (z3 && !w21Var.t) {
                            w21Var.t = true;
                            w21Var.B();
                        }
                        if (w21Var.c != 4 && w21Var.g < 0 && w21Var.f >= 0) {
                            if (z3) {
                                w21Var.u = false;
                            } else if (w21Var.t && !w21Var.h && !w21Var.u) {
                                w21Var.h = true;
                                w21Var.i++;
                                l21 l21Var = w21Var.a;
                                StringBuilder o = j19.o(j, "stall at ", ", buffered to ");
                                o.append(w21Var.f);
                                l21Var.a(o.toString());
                                w21Var.E();
                                w21Var.j();
                                w21Var.w();
                            }
                            if (z3 && !z5 && w21Var.h) {
                                w21Var.h = false;
                            }
                            w21Var.E();
                            w21Var.j();
                            w21Var.w();
                        } else {
                            w21Var.E();
                        }
                    }
                    s9aVar.b.postDelayed(s9aVar.n, 100L);
                    return;
                }
                return;
            default:
                if (!s9aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(jx8.c.a, 144179200);
                    yh3.a(200, 0, "bufferForPlaybackMs", "0");
                    yh3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    yh3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    yh3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    yh3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    yh3.a(200, 0, "bufferForPlaybackMs", "0");
                    yh3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    yh3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    yh3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    yh3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    yh3 yh3Var = new yh3(new xh0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    kd4 kd4Var = new kd4(a.b, new ki3(a.b));
                    Looper looper = s9aVar.a.getLooper();
                    alf.q(!kd4Var.A);
                    looper.getClass();
                    kd4Var.i = looper;
                    kd4Var.c(yh3Var);
                    ae4 a = kd4Var.a();
                    s9aVar.f = a;
                    a.i0(new e20(3, 0, 1, 1, false, 0, true), false);
                    s9aVar.f.R(s9aVar.i);
                    s9aVar.f.m.a(new t50(s9aVar, (byte) 2));
                    r9a r9aVar3 = s9aVar.g;
                    if (r9aVar3 != null && s9aVar.o) {
                        s9aVar.f.u1(r9aVar3.getSurface());
                    }
                    s9aVar.f.V(true);
                    w21 w21Var2 = s9aVar.e;
                    if (w21Var2.c == 0) {
                        w21Var2.a.a("start");
                        w21Var2.y();
                    }
                    s9aVar.b.postDelayed(s9aVar.n, 100L);
                    return;
                }
                return;
        }
    }
}
