package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class rhc {
    public final uy6 a;
    public final lhc b;
    public final sy0 c = new sy0();
    public final iq d = new iq();
    public final iq e = new iq();
    public final aj6 f;
    public final mhc g;
    public final vk4 h;
    public long i;
    public long j;
    public long k;
    public xic l;
    public long m;

    public rhc(uy6 uy6Var, lhc lhcVar, mhc mhcVar, vk4 vk4Var) {
        this.a = uy6Var;
        this.b = lhcVar;
        this.g = mhcVar;
        this.h = vk4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = xic.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        ip4 ip4Var;
        final uy6 uy6Var = this.a;
        yd3 yd3Var = (yd3) uy6Var.c;
        while (true) {
            aj6 aj6Var = this.f;
            int i = aj6Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) aj6Var.e)[aj6Var.a];
                Long l = (Long) this.e.j(j4);
                lhc lhcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    lhcVar.e(2);
                }
                vk4 vk4Var = this.h;
                vk4Var.b(1000 * j4);
                long j5 = this.m;
                long a = vk4Var.a();
                long j6 = vk4Var.h;
                lhc lhcVar2 = this.b;
                sy0 sy0Var = this.c;
                int a2 = lhcVar2.a(j4, j, j2, j5, false, false, a, j6, sy0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, sy0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            wtb.i(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        aj6Var.h();
                        yd3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                uy6 uy6Var2 = uy6Var;
                                switch (b) {
                                    case 0:
                                        ((yd3) uy6Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((yd3) uy6Var2.c).i.p();
                                        return;
                                }
                            }
                        });
                        do6 do6Var = (do6) yd3Var.d.remove();
                        go6 go6Var = do6Var.c;
                        on6 on6Var = do6Var.a;
                        int i2 = do6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        on6Var.c(i2);
                        Trace.endSection();
                        go6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long h = aj6Var.h();
                    xic xicVar = (xic) this.d.j(h);
                    if (xicVar != null && !xicVar.equals(xic.d) && !xicVar.equals(this.l)) {
                        this.l = xicVar;
                        hp4 hp4Var = new hp4();
                        hp4Var.z = xicVar.a;
                        hp4Var.A = xicVar.b;
                        hp4Var.s = lh7.n("video/raw");
                        uy6Var.b = new ip4(hp4Var);
                        yd3Var.j.execute(new kv2(uy6Var, xicVar, (byte) 29));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = sy0Var.b;
                    }
                    long j7 = j3;
                    if (lhcVar.e == 3) {
                        z2 = false;
                    }
                    lhcVar.e = 3;
                    lhcVar.k.getClass();
                    lhcVar.g = xec.T(SystemClock.elapsedRealtime());
                    if (z2 && yd3Var.f != null) {
                        yd3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                uy6 uy6Var2 = uy6Var;
                                switch (b) {
                                    case 0:
                                        ((yd3) uy6Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((yd3) uy6Var2.c).i.p();
                                        return;
                                }
                            }
                        });
                    }
                    ip4 ip4Var2 = (ip4) uy6Var.b;
                    if (ip4Var2 == null) {
                        ip4Var = new ip4(new hp4());
                    } else {
                        ip4Var = ip4Var2;
                    }
                    yd3Var.k.b(h, j7, ip4Var, null);
                    do6 do6Var2 = (do6) yd3Var.d.remove();
                    do6Var2.c.S0(do6Var2.a, do6Var2.b, j7);
                }
            } else {
                kr5.n();
                return;
            }
        }
    }
}
