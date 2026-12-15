package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class jpc {
    public final vj2 a;
    public final dpc b;
    public final a01 c = new a01();
    public final ir d = new ir();
    public final ir e = new ir();
    public final ix4 f;
    public final epc g;
    public final wn4 h;
    public long i;
    public long j;
    public long k;
    public qqc l;
    public long m;

    public jpc(vj2 vj2Var, dpc dpcVar, epc epcVar, wn4 wn4Var) {
        this.a = vj2Var;
        this.b = dpcVar;
        this.g = epcVar;
        this.h = wn4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = qqc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        hs4 hs4Var;
        final vj2 vj2Var = this.a;
        lg3 lg3Var = (lg3) vj2Var.c;
        while (true) {
            ix4 ix4Var = this.f;
            int i = ix4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) ix4Var.e)[ix4Var.a];
                Long l = (Long) this.e.m(j4);
                dpc dpcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    dpcVar.e(2);
                }
                wn4 wn4Var = this.h;
                wn4Var.b(1000 * j4);
                long j5 = this.m;
                long a = wn4Var.a();
                long j6 = wn4Var.h;
                dpc dpcVar2 = this.b;
                a01 a01Var = this.c;
                int a2 = dpcVar2.a(j4, j, j2, j5, false, false, a, j6, a01Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, a01Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            prb.b(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        ix4Var.i();
                        lg3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                vj2 vj2Var2 = vj2Var;
                                switch (b) {
                                    case 0:
                                        ((lg3) vj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((lg3) vj2Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                        qt6 qt6Var = (qt6) lg3Var.d.remove();
                        tt6 tt6Var = qt6Var.c;
                        bt6 bt6Var = qt6Var.a;
                        int i2 = qt6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        bt6Var.k(i2);
                        Trace.endSection();
                        tt6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = ix4Var.i();
                    qqc qqcVar = (qqc) this.d.m(i3);
                    if (qqcVar != null && !qqcVar.equals(qqc.d) && !qqcVar.equals(this.l)) {
                        this.l = qqcVar;
                        gs4 gs4Var = new gs4();
                        gs4Var.z = qqcVar.a;
                        gs4Var.A = qqcVar.b;
                        gs4Var.s = tm7.n("video/raw");
                        vj2Var.b = new hs4(gs4Var);
                        lg3Var.j.execute(new ty2(vj2Var, qqcVar, (byte) 27));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = a01Var.b;
                    }
                    long j7 = j3;
                    if (dpcVar.e == 3) {
                        z2 = false;
                    }
                    dpcVar.e = 3;
                    dpcVar.k.getClass();
                    dpcVar.g = nmc.T(SystemClock.elapsedRealtime());
                    if (z2 && lg3Var.f != null) {
                        lg3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                vj2 vj2Var2 = vj2Var;
                                switch (b) {
                                    case 0:
                                        ((lg3) vj2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((lg3) vj2Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                    }
                    hs4 hs4Var2 = (hs4) vj2Var.b;
                    if (hs4Var2 == null) {
                        hs4Var = new hs4(new gs4());
                    } else {
                        hs4Var = hs4Var2;
                    }
                    lg3Var.k.b(i3, j7, hs4Var, null);
                    qt6 qt6Var2 = (qt6) lg3Var.d.remove();
                    qt6Var2.c.S0(qt6Var2.a, qt6Var2.b, j7);
                }
            } else {
                g95.p();
                return;
            }
        }
    }
}
