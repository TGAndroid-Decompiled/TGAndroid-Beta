package defpackage;

import android.os.SystemClock;
public final class l1d {
    public final ab7 a;
    public final f1d b;
    public final g1d g;
    public final vs4 h;
    public long m;
    public final o11 c = new o11();
    public final js d = new js();
    public final js e = new js();
    public final s25 f = new s25(16);
    public long i = -9223372036854775807L;
    public l3d l = l3d.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public l1d(ab7 ab7Var, f1d f1dVar, g1d g1dVar, vs4 vs4Var) {
        this.a = ab7Var;
        this.b = f1dVar;
        this.g = g1dVar;
        this.h = vs4Var;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        ix4 ix4Var;
        final ab7 ab7Var = this.a;
        ek3 ek3Var = (ek3) ab7Var.c;
        while (true) {
            s25 s25Var = this.f;
            if (s25Var.c == 0) {
                return;
            }
            long f = s25Var.f();
            Long l = (Long) this.e.n(f);
            f1d f1dVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                f1dVar.e(2);
            }
            vs4 vs4Var = this.h;
            vs4Var.b(1000 * f);
            long j4 = this.m;
            long a = vs4Var.a();
            long j5 = vs4Var.h;
            f1d f1dVar2 = this.b;
            o11 o11Var = this.c;
            int a2 = f1dVar2.a(f, j, j2, j4, false, false, a, j5, o11Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, o11Var.a);
            }
            boolean z2 = true;
            if (a2 != 0 && a2 != 1) {
                if (a2 != 2 && a2 != 3) {
                    if (a2 != 4) {
                        if (a2 == 5) {
                            return;
                        }
                        w5c.h(String.valueOf(a2));
                        return;
                    }
                    this.j = f;
                } else {
                    this.j = f;
                    s25Var.k();
                    ek3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            ab7 ab7Var2 = ab7Var;
                            switch (b) {
                                case 0:
                                    ((ek3) ab7Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((ek3) ab7Var2.c).i.g0();
                                    return;
                            }
                        }
                    });
                    ((i3d) ek3Var.d.remove()).b();
                }
            } else {
                this.j = f;
                if (a2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                long k = s25Var.k();
                l3d l3dVar = (l3d) this.d.n(k);
                if (l3dVar != null && !l3dVar.equals(l3d.d) && !l3dVar.equals(this.l)) {
                    this.l = l3dVar;
                    hx4 hx4Var = new hx4();
                    hx4Var.z = l3dVar.a;
                    hx4Var.A = l3dVar.b;
                    hx4Var.s = zt7.n("video/raw");
                    ab7Var.b = new ix4(hx4Var);
                    ek3Var.j.execute(new dk3(ab7Var, l3dVar, (byte) 0));
                }
                if (z) {
                    j3 = System.nanoTime();
                } else {
                    j3 = o11Var.b;
                }
                long j6 = j3;
                if (f1dVar.e == 3) {
                    z2 = false;
                }
                f1dVar.e = 3;
                f1dVar.k.getClass();
                f1dVar.g = ayc.X(SystemClock.elapsedRealtime());
                if (z2 && ek3Var.f != null) {
                    ek3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            ab7 ab7Var2 = ab7Var;
                            switch (b) {
                                case 0:
                                    ((ek3) ab7Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((ek3) ab7Var2.c).i.g0();
                                    return;
                            }
                        }
                    });
                }
                ix4 ix4Var2 = (ix4) ab7Var.b;
                if (ix4Var2 == null) {
                    ix4Var = new ix4(new hx4());
                } else {
                    ix4Var = ix4Var2;
                }
                ek3Var.k.a(k, j6, ix4Var, null);
                ((i3d) ek3Var.d.remove()).a(j6);
            }
        }
    }
}
