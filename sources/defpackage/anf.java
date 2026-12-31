package defpackage;

import android.os.SystemClock;
public final class anf {
    public final e17 a;
    public final umf b;
    public final vmf g;
    public final fm4 h;
    public long m;
    public final wz0 c = new wz0();
    public final wr d = new wr();
    public final wr e = new wr();
    public final xv4 f = new xv4(16);
    public long i = -9223372036854775807L;
    public dpf l = dpf.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public anf(e17 e17Var, umf umfVar, vmf vmfVar, fm4 fm4Var) {
        this.a = e17Var;
        this.b = umfVar;
        this.g = vmfVar;
        this.h = fm4Var;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        qq4 qq4Var;
        final e17 e17Var = this.a;
        kf3 kf3Var = (kf3) e17Var.c;
        while (true) {
            xv4 xv4Var = this.f;
            if (xv4Var.c == 0) {
                return;
            }
            long f = xv4Var.f();
            Long l = (Long) this.e.n(f);
            umf umfVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                umfVar.e(2);
            }
            fm4 fm4Var = this.h;
            fm4Var.b(1000 * f);
            long j4 = this.m;
            long a = fm4Var.a();
            long j5 = fm4Var.h;
            umf umfVar2 = this.b;
            wz0 wz0Var = this.c;
            int a2 = umfVar2.a(f, j, j2, j4, false, false, a, j5, wz0Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, wz0Var.a);
            }
            boolean z2 = true;
            if (a2 != 0 && a2 != 1) {
                if (a2 != 2 && a2 != 3) {
                    if (a2 != 4) {
                        if (a2 == 5) {
                            return;
                        }
                        une.b(String.valueOf(a2));
                        return;
                    }
                    this.j = f;
                } else {
                    this.j = f;
                    xv4Var.k();
                    kf3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            e17 e17Var2 = e17Var;
                            switch (b) {
                                case 0:
                                    ((kf3) e17Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((kf3) e17Var2.c).i.O0();
                                    return;
                            }
                        }
                    });
                    ((apf) kf3Var.d.remove()).b();
                }
            } else {
                this.j = f;
                if (a2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                long k = xv4Var.k();
                dpf dpfVar = (dpf) this.d.n(k);
                if (dpfVar != null && !dpfVar.equals(dpf.d) && !dpfVar.equals(this.l)) {
                    this.l = dpfVar;
                    pq4 pq4Var = new pq4();
                    pq4Var.z = dpfVar.a;
                    pq4Var.A = dpfVar.b;
                    pq4Var.s = rj7.n("video/raw");
                    e17Var.b = new qq4(pq4Var);
                    kf3Var.j.execute(new jf3(e17Var, dpfVar, (byte) 0));
                }
                if (z) {
                    j3 = System.nanoTime();
                } else {
                    j3 = wz0Var.b;
                }
                long j6 = j3;
                if (umfVar.e == 3) {
                    z2 = false;
                }
                umfVar.e = 3;
                umfVar.k.getClass();
                umfVar.g = pjf.X(SystemClock.elapsedRealtime());
                if (z2 && kf3Var.f != null) {
                    kf3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            e17 e17Var2 = e17Var;
                            switch (b) {
                                case 0:
                                    ((kf3) e17Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((kf3) e17Var2.c).i.O0();
                                    return;
                            }
                        }
                    });
                }
                qq4 qq4Var2 = (qq4) e17Var.b;
                if (qq4Var2 == null) {
                    qq4Var = new qq4(new pq4());
                } else {
                    qq4Var = qq4Var2;
                }
                kf3Var.k.a(k, j6, qq4Var, null);
                ((apf) kf3Var.d.remove()).a(j6);
            }
        }
    }
}
