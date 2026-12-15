package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class iz9 implements Runnable {
    public final byte a;
    public final r0a b;

    public iz9(r0a r0aVar, byte b) {
        this.a = b;
        this.b = r0aVar;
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
        q0a q0aVar;
        byte b = this.a;
        byte b2 = 2;
        r0a r0aVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new iz9(r0aVar, (byte) 1));
                return;
            case 1:
                lz9.a0.remove(r0aVar);
                return;
            case 2:
                g11 g11Var = r0aVar.e;
                ArrayDeque arrayDeque = r0aVar.j;
                if (!r0aVar.h && r0aVar.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    q0a q0aVar2 = r0aVar.g;
                    if (q0aVar2 != null && q0aVar2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        r0aVar.p = -1L;
                    } else {
                        j2 = r0aVar.p;
                        if (j2 < 0) {
                            r0aVar.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != r0aVar.o) {
                        r0aVar.o = z2;
                        r0aVar.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        r0aVar.a("video ".concat(str));
                        r94 r94Var = r0aVar.f;
                        if (z2 && (q0aVar = r0aVar.g) != null) {
                            surface = q0aVar.getSurface();
                        } else {
                            surface = null;
                        }
                        r94Var.r1(surface);
                        g11Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        g11Var.E = b2;
                    }
                    int l0 = r0aVar.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        r0aVar.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = r0aVar.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, r0aVar.f.n()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (r0aVar.f.h() == 3 && r0aVar.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = r0aVar.q;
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
                                StringBuilder o = ft8.o(j, "stall at ", ", buffered to ");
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
                    r0aVar.b.postDelayed(r0aVar.n, 100L);
                    return;
                }
                return;
            default:
                if (!r0aVar.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(fp8.c.a, 144179200);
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
                    e94 e94Var = new e94(context, new df3(new kf3(a.b), (byte) 4), new j10(context, (byte) 1));
                    Looper looper = r0aVar.a.getLooper();
                    o7f.p(!e94Var.A);
                    looper.getClass();
                    e94Var.i = looper;
                    e94Var.b(af3Var);
                    r94 a = e94Var.a();
                    r0aVar.f = a;
                    a.i0(new y00(3, 0, 1, 1, false, 0, true), false);
                    r0aVar.f.R(r0aVar.i);
                    r0aVar.f.m.a(new j40(r0aVar, (byte) 2));
                    q0a q0aVar3 = r0aVar.g;
                    if (q0aVar3 != null && r0aVar.o) {
                        r0aVar.f.r1(q0aVar3.getSurface());
                    }
                    r0aVar.f.V(true);
                    g11 g11Var2 = r0aVar.e;
                    if (g11Var2.c == 0) {
                        g11Var2.a.a("start");
                        g11Var2.y();
                    }
                    r0aVar.b.postDelayed(r0aVar.n, 100L);
                    return;
                }
                return;
        }
    }
}
