package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class qmc {
    public final aj2 a;
    public final kmc b;
    public final qz0 c = new qz0();
    public final vq d = new vq();
    public final vq e = new vq();
    public final lw4 f;
    public final lmc g;
    public final bn4 h;
    public long i;
    public long j;
    public long k;
    public ync l;
    public long m;

    public qmc(aj2 aj2Var, kmc kmcVar, lmc lmcVar, bn4 bn4Var) {
        this.a = aj2Var;
        this.b = kmcVar;
        this.g = lmcVar;
        this.h = bn4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = ync.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        mr4 mr4Var;
        final aj2 aj2Var = this.a;
        pf3 pf3Var = (pf3) aj2Var.c;
        while (true) {
            lw4 lw4Var = this.f;
            int i = lw4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) lw4Var.e)[lw4Var.a];
                Long l = (Long) this.e.m(j4);
                kmc kmcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    kmcVar.e(2);
                }
                bn4 bn4Var = this.h;
                bn4Var.b(1000 * j4);
                long j5 = this.m;
                long a = bn4Var.a();
                long j6 = bn4Var.h;
                kmc kmcVar2 = this.b;
                qz0 qz0Var = this.c;
                int a2 = kmcVar2.a(j4, j, j2, j5, false, false, a, j6, qz0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, qz0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            xob.c(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        lw4Var.i();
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
                                        ((pf3) aj2Var2.c).i.B();
                                        return;
                                }
                            }
                        });
                        jr6 jr6Var = (jr6) pf3Var.d.remove();
                        mr6 mr6Var = jr6Var.c;
                        uq6 uq6Var = jr6Var.a;
                        int i2 = jr6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        uq6Var.c(i2);
                        Trace.endSection();
                        mr6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = lw4Var.i();
                    ync yncVar = (ync) this.d.m(i3);
                    if (yncVar != null && !yncVar.equals(ync.d) && !yncVar.equals(this.l)) {
                        this.l = yncVar;
                        lr4 lr4Var = new lr4();
                        lr4Var.z = yncVar.a;
                        lr4Var.A = yncVar.b;
                        lr4Var.s = uk7.n("video/raw");
                        aj2Var.b = new mr4(lr4Var);
                        pf3Var.j.execute(new yw2(aj2Var, yncVar, (byte) 28));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = qz0Var.b;
                    }
                    long j7 = j3;
                    if (kmcVar.e == 3) {
                        z2 = false;
                    }
                    kmcVar.e = 3;
                    kmcVar.k.getClass();
                    kmcVar.g = wjc.T(SystemClock.elapsedRealtime());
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
                                        ((pf3) aj2Var2.c).i.B();
                                        return;
                                }
                            }
                        });
                    }
                    mr4 mr4Var2 = (mr4) aj2Var.b;
                    if (mr4Var2 == null) {
                        mr4Var = new mr4(new lr4());
                    } else {
                        mr4Var = mr4Var2;
                    }
                    pf3Var.k.b(i3, j7, mr4Var, null);
                    jr6 jr6Var2 = (jr6) pf3Var.d.remove();
                    jr6Var2.c.S0(jr6Var2.a, jr6Var2.b, j7);
                }
            } else {
                ea5.o();
                return;
            }
        }
    }
}
