package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class blc {
    public final aj2 a;
    public final vkc b;
    public final pz0 c = new pz0();
    public final uq d = new uq();
    public final uq e = new uq();
    public final bw4 f;
    public final wkc g;
    public final rm4 h;
    public long i;
    public long j;
    public long k;
    public hmc l;
    public long m;

    public blc(aj2 aj2Var, vkc vkcVar, wkc wkcVar, rm4 rm4Var) {
        this.a = aj2Var;
        this.b = vkcVar;
        this.g = wkcVar;
        this.h = rm4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = hmc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        cr4 cr4Var;
        final aj2 aj2Var = this.a;
        pf3 pf3Var = (pf3) aj2Var.c;
        while (true) {
            bw4 bw4Var = this.f;
            int i = bw4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) bw4Var.e)[bw4Var.a];
                Long l = (Long) this.e.m(j4);
                vkc vkcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    vkcVar.e(2);
                }
                rm4 rm4Var = this.h;
                rm4Var.b(1000 * j4);
                long j5 = this.m;
                long a = rm4Var.a();
                long j6 = rm4Var.h;
                vkc vkcVar2 = this.b;
                pz0 pz0Var = this.c;
                int a2 = vkcVar2.a(j4, j, j2, j5, false, false, a, j6, pz0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, pz0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            jnb.g(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        bw4Var.i();
                        pf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                aj2 aj2Var2 = aj2Var;
                                switch (b) {
                                    case 0:
                                        ((pf3) aj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((pf3) aj2Var2.c).i.p();
                                        return;
                                }
                            }
                        });
                        wq6 wq6Var = (wq6) pf3Var.d.remove();
                        zq6 zq6Var = wq6Var.c;
                        hq6 hq6Var = wq6Var.a;
                        int i2 = wq6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        hq6Var.c(i2);
                        Trace.endSection();
                        zq6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = bw4Var.i();
                    hmc hmcVar = (hmc) this.d.m(i3);
                    if (hmcVar != null && !hmcVar.equals(hmc.d) && !hmcVar.equals(this.l)) {
                        this.l = hmcVar;
                        br4 br4Var = new br4();
                        br4Var.z = hmcVar.a;
                        br4Var.A = hmcVar.b;
                        br4Var.s = ik7.n("video/raw");
                        aj2Var.b = new cr4(br4Var);
                        pf3Var.j.execute(new yw2(aj2Var, hmcVar, (byte) 28));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = pz0Var.b;
                    }
                    long j7 = j3;
                    if (vkcVar.e == 3) {
                        z2 = false;
                    }
                    vkcVar.e = 3;
                    vkcVar.k.getClass();
                    vkcVar.g = gic.T(SystemClock.elapsedRealtime());
                    if (z2 && pf3Var.f != null) {
                        pf3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                aj2 aj2Var2 = aj2Var;
                                switch (b) {
                                    case 0:
                                        ((pf3) aj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((pf3) aj2Var2.c).i.p();
                                        return;
                                }
                            }
                        });
                    }
                    cr4 cr4Var2 = (cr4) aj2Var.b;
                    if (cr4Var2 == null) {
                        cr4Var = new cr4(new br4());
                    } else {
                        cr4Var = cr4Var2;
                    }
                    pf3Var.k.b(i3, j7, cr4Var, null);
                    wq6 wq6Var2 = (wq6) pf3Var.d.remove();
                    wq6Var2.c.S0(wq6Var2.a, wq6Var2.b, j7);
                }
            } else {
                u95.m();
                return;
            }
        }
    }
}
