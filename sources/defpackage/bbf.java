package defpackage;

import android.os.SystemClock;
public final class bbf {
    public final fj2 a;
    public final vaf b;
    public final waf g;
    public final ro4 h;
    public long m;
    public final h01 c = new h01();
    public final ur d = new ur();
    public final ur e = new ur();
    public final my4 f = new my4(16);
    public long i = -9223372036854775807L;
    public edf l = edf.d;
    public long j = -9223372036854775807L;
    public long k = -9223372036854775807L;

    public bbf(fj2 fj2Var, vaf vafVar, waf wafVar, ro4 ro4Var) {
        this.a = fj2Var;
        this.b = vafVar;
        this.g = wafVar;
        this.h = ro4Var;
    }

    public final void a(long j, long j2) {
        boolean z;
        long j3;
        dt4 dt4Var;
        final fj2 fj2Var = this.a;
        ah3 ah3Var = (ah3) fj2Var.c;
        while (true) {
            my4 my4Var = this.f;
            if (my4Var.c == 0) {
                return;
            }
            long f = my4Var.f();
            Long l = (Long) this.e.n(f);
            vaf vafVar = this.b;
            if (l != null && l.longValue() != this.m) {
                this.m = l.longValue();
                vafVar.e(2);
            }
            ro4 ro4Var = this.h;
            ro4Var.b(1000 * f);
            long j4 = this.m;
            long a = ro4Var.a();
            long j5 = ro4Var.h;
            vaf vafVar2 = this.b;
            h01 h01Var = this.c;
            int a2 = vafVar2.a(f, j, j2, j4, false, false, a, j5, h01Var);
            if (a2 != 5 && a2 != 4) {
                this.g.a(f, h01Var.a);
            }
            boolean z2 = true;
            if (a2 != 0 && a2 != 1) {
                if (a2 != 2 && a2 != 3) {
                    if (a2 != 4) {
                        if (a2 == 5) {
                            return;
                        }
                        vce.b(String.valueOf(a2));
                        return;
                    }
                    this.j = f;
                } else {
                    this.j = f;
                    my4Var.k();
                    ah3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            fj2 fj2Var2 = fj2Var;
                            switch (b) {
                                case 0:
                                    ((ah3) fj2Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((ah3) fj2Var2.c).i.p0();
                                    return;
                            }
                        }
                    });
                    ((bdf) ah3Var.d.remove()).b();
                }
            } else {
                this.j = f;
                if (a2 == 0) {
                    z = true;
                } else {
                    z = false;
                }
                long k = my4Var.k();
                edf edfVar = (edf) this.d.n(k);
                if (edfVar != null && !edfVar.equals(edf.d) && !edfVar.equals(this.l)) {
                    this.l = edfVar;
                    ct4 ct4Var = new ct4();
                    ct4Var.z = edfVar.a;
                    ct4Var.A = edfVar.b;
                    ct4Var.s = sm7.n("video/raw");
                    fj2Var.b = new dt4(ct4Var);
                    ah3Var.j.execute(new zg3(fj2Var, edfVar, (byte) 0));
                }
                if (z) {
                    j3 = System.nanoTime();
                } else {
                    j3 = h01Var.b;
                }
                long j6 = j3;
                if (vafVar.e == 3) {
                    z2 = false;
                }
                vafVar.e = 3;
                vafVar.k.getClass();
                vafVar.g = t7f.X(SystemClock.elapsedRealtime());
                if (z2 && ah3Var.f != null) {
                    ah3Var.j.execute(new Runnable() {
                        @Override
                        public final void run() {
                            byte b = r2;
                            fj2 fj2Var2 = fj2Var;
                            switch (b) {
                                case 0:
                                    ((ah3) fj2Var2.c).i.onFirstFrameRendered();
                                    return;
                                default:
                                    ((ah3) fj2Var2.c).i.p0();
                                    return;
                            }
                        }
                    });
                }
                dt4 dt4Var2 = (dt4) fj2Var.b;
                if (dt4Var2 == null) {
                    dt4Var = new dt4(new ct4());
                } else {
                    dt4Var = dt4Var2;
                }
                ah3Var.k.a(k, j6, dt4Var, null);
                ((bdf) ah3Var.d.remove()).a(j6);
            }
        }
    }
}
