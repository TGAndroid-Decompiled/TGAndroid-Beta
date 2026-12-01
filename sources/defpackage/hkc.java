package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class hkc {
    public final ni2 a;
    public final bkc b;
    public final dz0 c = new dz0();
    public final hq d = new hq();
    public final hq e = new hq();
    public final iv4 f;
    public final ckc g;
    public final xl4 h;
    public long i;
    public long j;
    public long k;
    public nlc l;
    public long m;

    public hkc(ni2 ni2Var, bkc bkcVar, ckc ckcVar, xl4 xl4Var) {
        this.a = ni2Var;
        this.b = bkcVar;
        this.g = ckcVar;
        this.h = xl4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = nlc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        jq4 jq4Var;
        final ni2 ni2Var = this.a;
        we3 we3Var = (we3) ni2Var.c;
        while (true) {
            iv4 iv4Var = this.f;
            int i = iv4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) iv4Var.e)[iv4Var.a];
                Long l = (Long) this.e.m(j4);
                bkc bkcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    bkcVar.e(2);
                }
                xl4 xl4Var = this.h;
                xl4Var.b(1000 * j4);
                long j5 = this.m;
                long a = xl4Var.a();
                long j6 = xl4Var.h;
                bkc bkcVar2 = this.b;
                dz0 dz0Var = this.c;
                int a2 = bkcVar2.a(j4, j, j2, j5, false, false, a, j6, dz0Var);
                if (a2 != 5 && a2 != 4) {
                    this.g.a(j4, dz0Var.a);
                }
                boolean z2 = true;
                if (a2 != 0 && a2 != 1) {
                    if (a2 != 2 && a2 != 3) {
                        if (a2 != 4) {
                            if (a2 == 5) {
                                return;
                            }
                            rmb.g(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        iv4Var.i();
                        we3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                ni2 ni2Var2 = ni2Var;
                                switch (b) {
                                    case 0:
                                        ((we3) ni2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((we3) ni2Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                        dq6 dq6Var = (dq6) we3Var.d.remove();
                        gq6 gq6Var = dq6Var.c;
                        op6 op6Var = dq6Var.a;
                        int i2 = dq6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        op6Var.c(i2);
                        Trace.endSection();
                        gq6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = iv4Var.i();
                    nlc nlcVar = (nlc) this.d.m(i3);
                    if (nlcVar != null && !nlcVar.equals(nlc.d) && !nlcVar.equals(this.l)) {
                        this.l = nlcVar;
                        iq4 iq4Var = new iq4();
                        iq4Var.z = nlcVar.a;
                        iq4Var.A = nlcVar.b;
                        iq4Var.s = pj7.n("video/raw");
                        ni2Var.b = new jq4(iq4Var);
                        we3Var.j.execute(new fw2(ni2Var, nlcVar, (byte) 28));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = dz0Var.b;
                    }
                    long j7 = j3;
                    if (bkcVar.e == 3) {
                        z2 = false;
                    }
                    bkcVar.e = 3;
                    bkcVar.k.getClass();
                    bkcVar.g = mhc.T(SystemClock.elapsedRealtime());
                    if (z2 && we3Var.f != null) {
                        we3Var.j.execute(new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                ni2 ni2Var2 = ni2Var;
                                switch (b) {
                                    case 0:
                                        ((we3) ni2Var2.c).i.onFirstFrameRendered();
                                        return;
                                    default:
                                        ((we3) ni2Var2.c).i.q();
                                        return;
                                }
                            }
                        });
                    }
                    jq4 jq4Var2 = (jq4) ni2Var.b;
                    if (jq4Var2 == null) {
                        jq4Var = new jq4(new iq4());
                    } else {
                        jq4Var = jq4Var2;
                    }
                    we3Var.k.b(i3, j7, jq4Var, null);
                    dq6 dq6Var2 = (dq6) we3Var.d.remove();
                    dq6Var2.c.S0(dq6Var2.a, dq6Var2.b, j7);
                }
            } else {
                a95.m();
                return;
            }
        }
    }
}
