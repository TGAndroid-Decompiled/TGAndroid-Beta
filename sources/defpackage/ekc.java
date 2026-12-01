package defpackage;

import android.os.SystemClock;
import android.os.Trace;
public final class ekc {
    public final ni2 a;
    public final yjc b;
    public final dz0 c = new dz0();
    public final hq d = new hq();
    public final hq e = new hq();
    public final jv4 f;
    public final zjc g;
    public final yl4 h;
    public long i;
    public long j;
    public long k;
    public klc l;
    public long m;

    public ekc(ni2 ni2Var, yjc yjcVar, zjc zjcVar, yl4 yl4Var) {
        this.a = ni2Var;
        this.b = yjcVar;
        this.g = zjcVar;
        this.h = yl4Var;
        ?? obj = new Object();
        obj.a = 0;
        obj.b = -1;
        obj.c = 0;
        obj.e = new long[16];
        obj.d = 15;
        this.f = obj;
        this.i = -9223372036854775807L;
        this.l = klc.d;
        this.j = -9223372036854775807L;
        this.k = -9223372036854775807L;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        kq4 kq4Var;
        final ni2 ni2Var = this.a;
        we3 we3Var = (we3) ni2Var.c;
        while (true) {
            jv4 jv4Var = this.f;
            int i = jv4Var.c;
            if (i == 0) {
                return;
            }
            if (i != 0) {
                long j4 = ((long[]) jv4Var.e)[jv4Var.a];
                Long l = (Long) this.e.m(j4);
                yjc yjcVar = this.b;
                if (l != null && l.longValue() != this.m) {
                    this.m = l.longValue();
                    yjcVar.e(2);
                }
                yl4 yl4Var = this.h;
                yl4Var.b(1000 * j4);
                long j5 = this.m;
                long a = yl4Var.a();
                long j6 = yl4Var.h;
                yjc yjcVar2 = this.b;
                dz0 dz0Var = this.c;
                int a2 = yjcVar2.a(j4, j, j2, j5, false, false, a, j6, dz0Var);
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
                            qmb.g(String.valueOf(a2));
                            return;
                        }
                        this.j = j4;
                    } else {
                        this.j = j4;
                        jv4Var.i();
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
                        eq6 eq6Var = (eq6) we3Var.d.remove();
                        hq6 hq6Var = eq6Var.c;
                        pp6 pp6Var = eq6Var.a;
                        int i2 = eq6Var.b;
                        Trace.beginSection("dropVideoBuffer");
                        pp6Var.c(i2);
                        Trace.endSection();
                        hq6Var.Y0(0, 1);
                    }
                } else {
                    this.j = j4;
                    if (a2 == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long i3 = jv4Var.i();
                    klc klcVar = (klc) this.d.m(i3);
                    if (klcVar != null && !klcVar.equals(klc.d) && !klcVar.equals(this.l)) {
                        this.l = klcVar;
                        jq4 jq4Var = new jq4();
                        jq4Var.z = klcVar.a;
                        jq4Var.A = klcVar.b;
                        jq4Var.s = pj7.n("video/raw");
                        ni2Var.b = new kq4(jq4Var);
                        we3Var.j.execute(new fw2(ni2Var, klcVar, (byte) 28));
                    }
                    if (z) {
                        j3 = System.nanoTime();
                    } else {
                        j3 = dz0Var.b;
                    }
                    long j7 = j3;
                    if (yjcVar.e == 3) {
                        z2 = false;
                    }
                    yjcVar.e = 3;
                    yjcVar.k.getClass();
                    yjcVar.g = jhc.T(SystemClock.elapsedRealtime());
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
                    kq4 kq4Var2 = (kq4) ni2Var.b;
                    if (kq4Var2 == null) {
                        kq4Var = new kq4(new jq4());
                    } else {
                        kq4Var = kq4Var2;
                    }
                    we3Var.k.b(i3, j7, kq4Var, null);
                    eq6 eq6Var2 = (eq6) we3Var.d.remove();
                    eq6Var2.c.S0(eq6Var2.a, eq6Var2.b, j7);
                }
            } else {
                b95.m();
                return;
            }
        }
    }
}
