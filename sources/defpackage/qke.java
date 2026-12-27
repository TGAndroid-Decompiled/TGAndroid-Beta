package defpackage;

import android.os.SystemClock;
public final class qke {
    public final sa7 a;
    public final kke b;
    public final lke g;
    public final ns4 h;
    public long m;
    public final i11 c = new i11();
    public final hs d = new hs();
    public final hs e = new hs();
    public final m25 f = new m25(16);
    public long i = -9223372036854775807L;
    public rme l = rme.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public qke(sa7 sa7Var, kke kkeVar, lke lkeVar, ns4 ns4Var) {
        this.a = sa7Var;
        this.b = kkeVar;
        this.g = lkeVar;
        this.h = ns4Var;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        cx4 cx4Var;
        final sa7 sa7Var = this.a;
        vj3 vj3Var = (vj3) sa7Var.c;
        while (true) {
            m25 m25Var = this.f;
            if (m25Var.c == 0) {
                return;
            }
            long f = m25Var.f();
            Long l = (Long) this.e.n(f);
            kke kkeVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                kkeVar.e(2);
            }
            ns4 ns4Var = this.h;
            ns4Var.b(1000 * f);
            long j4 = this.m;
            long a = ns4Var.a();
            long j5 = ns4Var.h;
            kke kkeVar2 = this.b;
            i11 i11Var = this.c;
            int a2 = kkeVar2.a(f, j, j2, j4, false, false, a, j5, i11Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, i11Var.a);
            }
            boolean z2 = true;
            if (a2 != 0 && a2 != 1) {
                if (a2 != 2 && a2 != 3) {
                    if (a2 != 4) {
                        if (a2 == 5) {
                            return;
                        }
                        dld.b(String.valueOf(a2));
                        return;
                    }
                    this.j = f;
                } else {
                    this.j = f;
                    m25Var.k();
                    vj3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            sa7 sa7Var2 = sa7Var;
                            switch (b) {
                                case 0:
                                    ((vj3) sa7Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((vj3) sa7Var2.c).i.l0();
                                    return;
                            }
                        }
                    });
                    ((ome) vj3Var.d.remove()).b();
                }
            } else {
                this.j = f;
                if (a2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                long k = m25Var.k();
                rme rmeVar = (rme) this.d.n(k);
                if (rmeVar != null && !rmeVar.equals(rme.d) && !rmeVar.equals(this.l)) {
                    this.l = rmeVar;
                    bx4 bx4Var = new bx4();
                    bx4Var.z = rmeVar.a;
                    bx4Var.A = rmeVar.b;
                    bx4Var.s = vt7.n("video/raw");
                    sa7Var.b = new cx4(bx4Var);
                    vj3Var.j.execute(new uj3(sa7Var, rmeVar, (byte) 0));
                }
                if (z) {
                    j3 = System.nanoTime();
                } else {
                    j3 = i11Var.b;
                }
                long j6 = j3;
                if (kkeVar.e == 3) {
                    z2 = false;
                }
                kkeVar.e = 3;
                kkeVar.k.getClass();
                kkeVar.g = ghe.X(SystemClock.elapsedRealtime());
                if (z2 && vj3Var.f != null) {
                    vj3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            sa7 sa7Var2 = sa7Var;
                            switch (b) {
                                case 0:
                                    ((vj3) sa7Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((vj3) sa7Var2.c).i.l0();
                                    return;
                            }
                        }
                    });
                }
                cx4 cx4Var2 = (cx4) sa7Var.b;
                if (cx4Var2 == null) {
                    cx4Var = new cx4(new bx4());
                } else {
                    cx4Var = cx4Var2;
                }
                vj3Var.k.a(k, j6, cx4Var, null);
                ((ome) vj3Var.d.remove()).a(j6);
            }
        }
    }
}
