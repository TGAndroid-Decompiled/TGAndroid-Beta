package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class jx9 implements Runnable {
    public final byte a;
    public final uy9 b;

    public jx9(uy9 uy9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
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
        ty9 ty9Var;
        byte b = this.a;
        byte b2 = 2;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new jx9(uy9Var, (byte) 1));
                return;
            case 1:
                nx9.a0.remove(uy9Var);
                return;
            case 2:
                b11 b11Var = uy9Var.e;
                ArrayDeque arrayDeque = uy9Var.j;
                if (!uy9Var.h && uy9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    ty9 ty9Var2 = uy9Var.g;
                    if (ty9Var2 != null && ty9Var2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        uy9Var.p = -1L;
                    } else {
                        j2 = uy9Var.p;
                        if (j2 < 0) {
                            uy9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != uy9Var.o) {
                        uy9Var.o = z2;
                        uy9Var.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        uy9Var.a("video ".concat(str));
                        x84 x84Var = uy9Var.f;
                        if (z2 && (ty9Var = uy9Var.g) != null) {
                            surface = ty9Var.getSurface();
                        } else {
                            surface = null;
                        }
                        x84Var.r1(surface);
                        b11Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        b11Var.E = b2;
                    }
                    int l0 = uy9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        uy9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = uy9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, uy9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (uy9Var.f.h() == 3 && uy9Var.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = uy9Var.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        b11Var.p = j;
                        boolean z5 = b11Var.q;
                        b11Var.q = z3;
                        if (z3 && !b11Var.t) {
                            b11Var.t = true;
                            b11Var.B();
                        }
                        if (b11Var.c != 4 && b11Var.g < 0 && b11Var.f >= 0) {
                            if (z3) {
                                b11Var.u = false;
                            } else if (b11Var.t && !b11Var.h && !b11Var.u) {
                                b11Var.h = true;
                                b11Var.i++;
                                q01 q01Var = b11Var.a;
                                StringBuilder o = er8.o(j, "stall at ", ", buffered to ");
                                o.append(b11Var.f);
                                q01Var.a(o.toString());
                                b11Var.E();
                                b11Var.j();
                                b11Var.w();
                            }
                            if (z3 && !z5 && b11Var.h) {
                                b11Var.h = false;
                            }
                            b11Var.E();
                            b11Var.j();
                            b11Var.w();
                        } else {
                            b11Var.E();
                        }
                    }
                    uy9Var.b.postDelayed(uy9Var.n, 100L);
                    return;
                }
                return;
            default:
                if (!uy9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(cn8.c.a, 144179200);
                    je3.a(200, 0, "bufferForPlaybackMs", "0");
                    je3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    je3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    je3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    je3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    je3.a(200, 0, "bufferForPlaybackMs", "0");
                    je3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    je3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    je3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    je3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    je3 je3Var = new je3(new fg0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    Context context = a.b;
                    k84 k84Var = new k84(context, new me3(new te3(a.b), (byte) 4), new e10(context, (byte) 1));
                    Looper looper = uy9Var.a.getLooper();
                    u4f.p(!k84Var.A);
                    looper.getClass();
                    k84Var.i = looper;
                    k84Var.b(je3Var);
                    x84 a = k84Var.a();
                    uy9Var.f = a;
                    a.i0(new t00(3, 0, 1, 1, false, 0, true), false);
                    uy9Var.f.R(uy9Var.i);
                    uy9Var.f.m.a(new e40(uy9Var, (byte) 2));
                    ty9 ty9Var3 = uy9Var.g;
                    if (ty9Var3 != null && uy9Var.o) {
                        uy9Var.f.r1(ty9Var3.getSurface());
                    }
                    uy9Var.f.V(true);
                    b11 b11Var2 = uy9Var.e;
                    if (b11Var2.c == 0) {
                        b11Var2.a.a("start");
                        b11Var2.y();
                    }
                    uy9Var.b.postDelayed(uy9Var.n, 100L);
                    return;
                }
                return;
        }
    }
}
