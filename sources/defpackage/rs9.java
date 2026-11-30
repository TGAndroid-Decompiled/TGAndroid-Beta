package defpackage;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.messenger.a;
public final class rs9 implements Runnable {
    public final byte a;
    public final au9 b;

    public rs9(au9 au9Var, byte b) {
        this.a = b;
        this.b = au9Var;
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
        zt9 zt9Var;
        byte b = this.a;
        byte b2 = 2;
        au9 au9Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new rs9(au9Var, (byte) 1));
                return;
            case 1:
                us9.a0.remove(au9Var);
                return;
            case 2:
                yz0 yz0Var = au9Var.e;
                ArrayDeque arrayDeque = au9Var.j;
                if (!au9Var.h && au9Var.f != null) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    zt9 zt9Var2 = au9Var.g;
                    if (zt9Var2 != null && zt9Var2.b()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long j2 = -1;
                    if (z) {
                        au9Var.p = -1L;
                    } else {
                        j2 = au9Var.p;
                        if (j2 < 0) {
                            au9Var.p = elapsedRealtime;
                            j2 = elapsedRealtime;
                        }
                    }
                    if (!z && elapsedRealtime - j2 >= 1500) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 != au9Var.o) {
                        au9Var.o = z2;
                        au9Var.q = elapsedRealtime;
                        if (z2) {
                            str = "on";
                        } else {
                            str = "off";
                        }
                        au9Var.c("video ".concat(str));
                        b74 b74Var = au9Var.f;
                        if (z2 && (zt9Var = au9Var.g) != null) {
                            surface = zt9Var.getSurface();
                        } else {
                            surface = null;
                        }
                        b74Var.r1(surface);
                        yz0Var.getClass();
                        if (!z2) {
                            b2 = 1;
                        }
                        yz0Var.E = b2;
                    }
                    int l0 = au9Var.f.l0();
                    if (l0 > 1) {
                        int i = l0 - 1;
                        au9Var.f.P(0, i);
                        for (int i2 = 0; i2 < i && !arrayDeque.isEmpty(); i2++) {
                            arrayDeque.pollFirst();
                        }
                    }
                    int l02 = au9Var.f.l0();
                    Iterator it = arrayDeque.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            Long l = (Long) it.next();
                            int i4 = i3 + 1;
                            if (i3 == l02) {
                                j = Math.max(0L, au9Var.f.k()) + l.longValue();
                            } else {
                                i3 = i4;
                            }
                        } else {
                            j = -1;
                        }
                    }
                    if (au9Var.f.h() == 3 && au9Var.f.s()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j3 = au9Var.q;
                    if (j3 >= 0 && elapsedRealtime - j3 < 500) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (j >= 0 && (z3 || !z4)) {
                        yz0Var.p = j;
                        boolean z5 = yz0Var.q;
                        yz0Var.q = z3;
                        if (z3 && !yz0Var.t) {
                            yz0Var.t = true;
                            yz0Var.B();
                        }
                        if (yz0Var.c != 4 && yz0Var.g < 0 && yz0Var.f >= 0) {
                            if (z3) {
                                yz0Var.u = false;
                            } else if (yz0Var.t && !yz0Var.h && !yz0Var.u) {
                                yz0Var.h = true;
                                yz0Var.i++;
                                nz0 nz0Var = yz0Var.a;
                                StringBuilder o = km8.o(j, "stall at ", ", buffered to ");
                                o.append(yz0Var.f);
                                nz0Var.c(o.toString());
                                yz0Var.E();
                                yz0Var.j();
                                yz0Var.w();
                            }
                            if (z3 && !z5 && yz0Var.h) {
                                yz0Var.h = false;
                            }
                            yz0Var.E();
                            yz0Var.j();
                            yz0Var.w();
                        } else {
                            yz0Var.E();
                        }
                    }
                    au9Var.b.postDelayed(au9Var.n, 100L);
                    return;
                }
                return;
            default:
                if (!au9Var.h) {
                    HashMap hashMap = new HashMap();
                    hashMap.put(ki8.c.a, 144179200);
                    nc3.a(200, 0, "bufferForPlaybackMs", "0");
                    nc3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    nc3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    nc3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    nc3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    nc3.a(200, 0, "bufferForPlaybackMs", "0");
                    nc3.a(200, 0, "bufferForPlaybackAfterRebufferMs", "0");
                    nc3.a(1000, 200, "minBufferMs", "bufferForPlaybackMs");
                    nc3.a(1000, 200, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
                    nc3.a(30000, 1000, "maxBufferMs", "minBufferMs");
                    nc3 nc3Var = new nc3(new cf0(), 1000, 1000, 30000, 30000, 200, 200, 200, 200, true, hashMap);
                    Context context = a.b;
                    o64 o64Var = new o64(context, new qc3(new xc3(a.b), (byte) 4), new a00(context, (byte) 1));
                    Looper looper = au9Var.a.getLooper();
                    yye.p(!o64Var.A);
                    looper.getClass();
                    o64Var.i = looper;
                    o64Var.b(nc3Var);
                    b74 a = o64Var.a();
                    au9Var.f = a;
                    a.i0(new nz(3, 0, 1, 1, false, 0, true), false);
                    au9Var.f.R(au9Var.i);
                    au9Var.f.m.a(new b30(au9Var, (byte) 2));
                    zt9 zt9Var3 = au9Var.g;
                    if (zt9Var3 != null && au9Var.o) {
                        au9Var.f.r1(zt9Var3.getSurface());
                    }
                    au9Var.f.V(true);
                    yz0 yz0Var2 = au9Var.e;
                    if (yz0Var2.c == 0) {
                        yz0Var2.a.c("start");
                        yz0Var2.y();
                    }
                    au9Var.b.postDelayed(au9Var.n, 100L);
                    return;
                }
                return;
        }
    }
}
