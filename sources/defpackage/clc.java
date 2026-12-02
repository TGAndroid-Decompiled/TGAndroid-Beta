package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class clc {
    public final aj2 a;
    public final wkc b;
    public final pz0 c = new pz0();
    public final uq d = new uq();
    public final uq e = new uq();
    public final cw4 f;
    public final xkc g;
    public final sm4 h;
    public long i;
    public long j;
    public long k;
    public imc l;
    public long m;

    public clc(aj2 aj2Var, wkc wkcVar, xkc xkcVar, sm4 sm4Var) {
        this.a = aj2Var;
        this.b = wkcVar;
        this.g = xkcVar;
        this.h = sm4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = imc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        dr4 dr4Var;
        final aj2 aj2Var = this.a;
        pf3 pf3Var = (pf3) aj2Var.c;
        while (true) {
            cw4 cw4Var = this.f;
            int i = cw4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) cw4Var.e)[cw4Var.a];
                Long l = (Long) this.e.m(j4);
                wkc wkcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    wkcVar.e(2);
                }
                sm4 sm4Var = this.h;
                sm4Var.b(1000 * j4);
                long j5 = this.m;
                long a = sm4Var.a();
                long j6 = sm4Var.h;
                wkc wkcVar2 = this.b;
                pz0 pz0Var = this.c;
                int a2 = wkcVar2.a(j4, j, j2, j5, false, false, a, j6, pz0Var);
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
                            knb.g(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        cw4Var.i();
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
                        xq6 xq6Var = (xq6) pf3Var.d.remove();
                        ar6 ar6Var = xq6Var.c;
                        iq6 iq6Var = xq6Var.a;
                        int i2 = xq6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        iq6Var.c(i2);
                        Trace.endSection();
                        ar6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = cw4Var.i();
                    imc imcVar = (imc) this.d.m(i3);
                    if (imcVar != null && !imcVar.equals(imc.d) && !imcVar.equals(this.l)) {
                        this.l = imcVar;
                        cr4 cr4Var = new cr4();
                        cr4Var.z = imcVar.a;
                        cr4Var.A = imcVar.b;
                        cr4Var.s = jk7.n("video/raw");
                        aj2Var.b = new dr4(cr4Var);
                        pf3Var.j.execute(new yw2(aj2Var, imcVar, (byte) 28));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = pz0Var.b;
                    }
                    long j7 = j3;
                    if (wkcVar.e == 3) {
                        z2 = false;
                    }
                    wkcVar.e = 3;
                    wkcVar.k.getClass();
                    wkcVar.g = hic.T(SystemClock.elapsedRealtime());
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
                    dr4 dr4Var2 = (dr4) aj2Var.b;
                    if (dr4Var2 == null) {
                        dr4Var = new dr4(new cr4());
                    } else {
                        dr4Var = dr4Var2;
                    }
                    pf3Var.k.b(i3, j7, dr4Var, null);
                    xq6 xq6Var2 = (xq6) pf3Var.d.remove();
                    xq6Var2.c.S0(xq6Var2.a, xq6Var2.b, j7);
                }
            } else {
                v95.m();
                return;
            }
        }
    }
}
